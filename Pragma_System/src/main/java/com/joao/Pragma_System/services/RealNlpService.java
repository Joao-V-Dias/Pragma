package com.joao.Pragma_System.services;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.joao.Pragma_System.models.Documento;
import com.joao.Pragma_System.models.TermoComplexo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@Primary
public class RealNlpService implements NlpService {

    @Value("${pragma.ai.api-key:}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    private static final Map<String, String> LEGAL_DICTIONARY = new HashMap<>();

    static {
        LEGAL_DICTIONARY.put("adesão", "Contrato com regras pré-definidas por uma das partes.");
        LEGAL_DICTIONARY.put("pecúnia", "Dinheiro ou valor monetário.");
        LEGAL_DICTIONARY.put("inadimplemento", "Descumprimento de obrigação ou falta de pagamento.");
        LEGAL_DICTIONARY.put("rescisão", "Encerramento ou cancelamento de um contrato.");
        LEGAL_DICTIONARY.put("moratória", "Referente ao atraso (ex: multa por atraso).");
        LEGAL_DICTIONARY.put("foro", "Local designado para resolver disputas judiciais.");
        LEGAL_DICTIONARY.put("leonina", "Cláusula abusiva que beneficia injustamente um lado.");
        LEGAL_DICTIONARY.put("vulnerabilidade", "Situação de fraqueza ou desvantagem de uma das partes.");
        LEGAL_DICTIONARY.put("exequibilidade", "Capacidade de um contrato ser executado judicialmente.");
        LEGAL_DICTIONARY.put("outorgante", "Pessoa que concede ou dá poderes a outra.");
        LEGAL_DICTIONARY.put("outorgado", "Pessoa que recebe os poderes ou direitos.");
        LEGAL_DICTIONARY.put("subsidiária", "Responsabilidade que ocorre apenas se a principal falhar.");
        LEGAL_DICTIONARY.put("solidária", "Responsabilidade compartilhada igualmente entre as partes.");
        LEGAL_DICTIONARY.put("cláusula penal", "Multa prevista para caso de descumprimento.");
        LEGAL_DICTIONARY.put("distrato", "Acordo para encerrar um contrato existente.");
        LEGAL_DICTIONARY.put("nulidade", "Invalidação total de ato jurídico desde sua origem.");
        LEGAL_DICTIONARY.put("anulabilidade", "Possibilidade de invalidar ato jurídico por vício.");
        LEGAL_DICTIONARY.put("prescrição", "Perda do direito de ação por decurso de prazo.");
        LEGAL_DICTIONARY.put("decadência", "Extinção do próprio direito por não exercício.");
        LEGAL_DICTIONARY.put("novação", "Substituição de obrigação antiga por nova.");
        LEGAL_DICTIONARY.put("sub-rogação", "Transferência de crédito ou dívida para terceiro.");
        LEGAL_DICTIONARY.put("compensação", "Extinção de dívidas recíprocas entre partes.");
        LEGAL_DICTIONARY.put("remissão", "Perdão ou renúncia a crédito existente.");
        LEGAL_DICTIONARY.put("pacto comissório", "Cláusula que autoriza perda do bem em inadimplência.");
        LEGAL_DICTIONARY.put("forum prorrogatum", "Acordo para competência judicial diversa da original.");
        LEGAL_DICTIONARY.put("litisconsórcio", "Pluralidade de partes no mesmo polo processual.");
        LEGAL_DICTIONARY.put("coisa julgada", "Imutabilidade da decisão judicial definitiva.");
        LEGAL_DICTIONARY.put("boa-fé objetiva", "Dever de lealdade e cooperação contratual.");
        LEGAL_DICTIONARY.put("onerosidade excessiva", "Desequilíbrio contratual por fatos imprevisíveis.");
        LEGAL_DICTIONARY.put("interpretação integrativa", "Completamento de contrato por normas legais.");

        LEGAL_DICTIONARY.put("instrumento particular", "Documento privado com validade legal.");
        LEGAL_DICTIONARY.put("devidos fins de direito", "Finalidade legal reconhecida pelo ordenamento jurídico.");
        LEGAL_DICTIONARY.put("manifestação expressa de vontade", "Declaração clara e inequívoca da intenção.");
        LEGAL_DICTIONARY.put("plena validade jurídica", "Eficácia total perante a lei.");
        LEGAL_DICTIONARY.put("princípio da boa-fé", "Dever de agir com lealdade e honestidade.");
        LEGAL_DICTIONARY.put("princípio da legalidade", "Submissão obrigatória à lei.");
        LEGAL_DICTIONARY.put("segurança jurídica", "Estabilidade e previsibilidade das relações jurídicas.");
        LEGAL_DICTIONARY.put("prova inequívoca", "Meio de prova claro e indiscutível.");
        LEGAL_DICTIONARY.put("consignado", "Declarado formalmente no documento.");
        LEGAL_DICTIONARY.put("fiel cumprimento", "Cumprimento integral e correto das obrigações.");
        LEGAL_DICTIONARY.put("sanções cabíveis", "Punições previstas em lei para descumprimento.");
        LEGAL_DICTIONARY.put("legislação vigente", "Conjunto de leis atualmente em vigor.");
        LEGAL_DICTIONARY.put("regulares efeitos legais", "Efeitos jurídicos normais e esperados.");
        LEGAL_DICTIONARY.put("obrigando herdeiros e sucessores", "Vinculando também os sucessores das partes.");
        LEGAL_DICTIONARY.put("irrevogável", "Que não pode ser revogado ou desfeito.");
        LEGAL_DICTIONARY.put("irretratável", "Que não pode ser retratado ou retirado.");
        LEGAL_DICTIONARY.put("ressalvadas as hipóteses", "Exceto nos casos expressamente previstos.");
    }

    @Override
    public Documento processText(String text) {
        if (text == null || text.trim().isEmpty()) {
            return new Documento(UUID.randomUUID().toString(), "", new ArrayList<>());
        }

        List<TermoComplexo> identifiedTerms;

        if (apiKey != null && !apiKey.isEmpty()) {
            identifiedTerms = callGeminiApi(text);
        } else {
            identifiedTerms = useLocalDictionary(text);
        }

        return new Documento(UUID.randomUUID().toString(), text, identifiedTerms);
    }

    private List<TermoComplexo> callGeminiApi(String text) {
        // 1. ATUALIZAÇÃO DO MODELO: gemini-3.1-flash é o modelo atual em 2026
        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.1-flash:generateContent?key=" + apiKey;

        String prompt = "Identifique termos jurídicos complexos neste texto e explique-os para leigos. " +
                "Responda EXCLUSIVAMENTE com um array JSON no formato: [{\"termo\": \"...\", \"explicacao\": \"...\"}]. " +
                "Texto: " + text;

        try {
            // 2. ATUALIZAÇÃO DO CORPO: Adicionado generationConfig para forçar JSON Mode
            Map<String, Object> requestBody = Map.of(
                "contents", List.of(
                    Map.of("parts", List.of(Map.of("text", prompt)))
                ),
                "generationConfig", Map.of(
                    "response_mime_type", "application/json"
                )
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            String response = restTemplate.postForObject(url, entity, String.class);
            
            JsonNode root = objectMapper.readTree(response);
            String aiTextResponse = root.path("candidates").get(0)
                                        .path("content").path("parts").get(0)
                                        .path("text").asText();
            
            // O JSON Mode garante que não venha markdown (```json), mas mantemos o trim() por segurança
            return objectMapper.readValue(aiTextResponse.trim(), 
                objectMapper.getTypeFactory().constructCollectionType(List.class, TermoComplexo.class));
        } catch (Exception e) {
            System.err.println("Erro ao chamar API do Gemini: " + e.getMessage());
            return useLocalDictionary(text);
        }
    }

    private List<TermoComplexo> useLocalDictionary(String text) {
        List<TermoComplexo> terms = new ArrayList<>();
        for (Map.Entry<String, String> entry : LEGAL_DICTIONARY.entrySet()) {
            String term = entry.getKey();
            Pattern pattern = Pattern.compile("\\b" + Pattern.quote(term) + "\\b", Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(text);
            
            if (matcher.find()) {
                terms.add(new TermoComplexo(term, entry.getValue()));
            }
        }
        return terms;
    }
}
