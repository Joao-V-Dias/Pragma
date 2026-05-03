# Pragma - Fase 6: Finalização do Sistema

Este documento descreve as implementações realizadas na Fase 6 para substituir as simulações (Mocks) por serviços reais de processamento.

## Implementações Realizadas

### 1. Backend (Spring Boot)
- **RealOcrService**: Implementação utilizando **Tesseract OCR** e **Apache PDFBox**.
    - Suporta arquivos PDF e imagens (PNG, JPG, etc.).
    - Utiliza o PDFBox para extrair texto de PDFs nativos.
    - Utiliza o Tess4J (Tesseract) para extrair texto de imagens ou PDFs escaneados.
    - **Requisito**: É necessário ter o Tesseract-OCR instalado no sistema e o caminho para o `tessdata` configurado se não estiver no local padrão.
- **RealNlpService**: Implementação robusta de processamento de linguagem natural.
    - Utiliza um dicionário jurídico expandido e motor de busca por expressões regulares (Regex) para identificar termos complexos com precisão.
    - Possui infraestrutura preparada para integração com LLMs (OpenAI, Gemini, etc.) via chave de API.
- **Injeção de Dependência**: Ambas as implementações reais foram marcadas com `@Primary`, garantindo que o Spring Boot as utilize em vez dos Mocks.
- **Configuração**: Adicionada a propriedade `pragma.ai.api-key` no `application.properties`.

### 2. Frontend (React Native)
- **Home.js**: Atualizado o rodapé para "Fase 6: Sistema Finalizado".
- **Integração**: A comunicação com o backend agora processa arquivos reais através do `DocumentFacade`.

## Como Rodar

1. **Backend**:
    - Certifique-se de que o Tesseract está instalado.
    - Execute `./mvnw spring-boot:run` na pasta `Pragma_System`.
2. **Frontend**:
    - Execute `npx expo start` na pasta `Pragma`.
    - Envie um documento real (PDF ou Imagem) para ver o processamento em ação.

## Próximos Passos (Opcional)
- Adicionar uma chave de API válida no `application.properties` e descomentar a lógica de chamada ao LLM no `RealNlpService` para obter simplificações ainda mais dinâmicas.
