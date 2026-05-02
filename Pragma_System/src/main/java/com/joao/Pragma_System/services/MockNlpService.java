package com.joao.Pragma_System.services;

import com.joao.Pragma_System.models.Documento;
import com.joao.Pragma_System.models.TermoComplexo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class MockNlpService implements NlpService {

    private static final Map<String, String> JARGONS = new HashMap<>();

    static {
        JARGONS.put("adesão", "Um contrato onde as regras já estão prontas e você apenas aceita.");
        JARGONS.put("pecúnia", "Dinheiro.");
        JARGONS.put("inadimplemento", "Falta de pagamento ou descumprimento de uma obrigação.");
        JARGONS.put("rescisão contratual", "Cancelamento do contrato.");
        JARGONS.put("multa moratória", "Multa cobrada pelo atraso no pagamento.");
        JARGONS.put("foro", "A cidade ou local onde um processo judicial deve ser julgado.");
        JARGONS.put("cláusula leonina", "Uma regra no contrato que beneficia apenas um dos lados, sendo muito injusta.");
    }

    @Override
    public Documento processText(String text) {
        List<TermoComplexo> termosEncontrados = new ArrayList<>();
        String textLower = text.toLowerCase();

        for (Map.Entry<String, String> entry : JARGONS.entrySet()) {
            if (textLower.contains(entry.getKey())) {
                termosEncontrados.add(new TermoComplexo(entry.getKey(), entry.getValue()));
            }
        }

        return new Documento(UUID.randomUUID().toString(), text, termosEncontrados);
    }
}
