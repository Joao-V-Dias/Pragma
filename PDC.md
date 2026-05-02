# Plano de Desenvolvimento de Software: Pragma

## 1. Arquitetura e Padrões de Projeto
* **Padrão Arquitetural:** MVC (Model-View-Controller).
    * **Model:** Entidades de negócio (Documento, Cláusula, Traducao).
    * **View:** Interface mobile em React Native (JavaScript puro, sem TypeScript).
    * **Controller:** Controladores REST no Spring Boot gerenciando o fluxo de dados.
* **Padrões de Projeto Aplicados:**
    * **Strategy:** Para alternar entre os serviços "Mockados" de IA/OCR durante os testes e as implementações reais finais.
    * [cite_start]**Facade:** Para simplificar a chamada do frontend aos serviços complexos de Processamento de Linguagem Natural (PLN) e OCR do backend[cite: 32].
    * **DTO (Data Transfer Object):** Para garantir a segurança e transitar apenas os dados necessários entre o backend e o React Native.

---

## Fase 1: Configuração do Ambiente e Esqueleto do Projeto
**Objetivo:** Estabelecer a base do projeto para que tanto o backend quanto o frontend consigam se comunicar.

* **Backend (Spring Boot):**
    * Criar o projeto Spring Boot com as dependências web básicas.
    * Estruturar as pastas no padrão MVC (`models`, `controllers`, `services`, `repositories`).
    * Criar um endpoint simples de "Health Check" (ex: `/api/status`).
* **Frontend (React Native sem TS):**
    * Inicializar o projeto React Native.
    * Criar a estrutura básica de pastas (`src/views`, `src/services`, `src/components`).
    * Criar uma tela inicial estática.
* **Teste da Etapa:**
    * Rodar o Spring Boot localmente e disparar uma requisição `GET` para o `/api/status`.
    * Rodar o emulador Android ou o dispositivo físico e verificar se a tela inicial carrega sem erros.

---

## Fase 2: Domínio e Mocks de Serviço (Backend)
**Objetivo:** Criar a lógica de negócios e simular os processamentos complexos (OCR e PLN) para testar o fluxo sem depender de inteligência artificial real.

* **Implementação (Model):**
    * Criar as entidades `Documento` e `TermoComplexo`.
* **Implementação (Services & Strategy):**
    * Criar interfaces `OcrService` e `NlpService`.
    * Criar implementações Mock (`MockOcrService` e `MockNlpService`) que retornam dados fixos. 
    * [cite_start]O mock do NLP deve identificar jargões pré-definidos no código e retornar a tradução em linguagem simples[cite: 27, 30].
* **Teste da Etapa:**
    * [cite_start]Criar testes unitários no Spring Boot para garantir que os serviços Mockados recebem um input e devolvem a entidade `Documento` estruturada com as cláusulas críticas destacadas[cite: 39].

---

## Fase 3: Controladores e API REST (Backend)
**Objetivo:** Expor os serviços mockados para o mundo externo através de rotas HTTP.

* **Implementação (Controller):**
    * Criar o `DocumentController` com a rota `POST /api/documents/simplify`.
    * [cite_start]Implementar a lógica de recebimento do arquivo e chamada do Facade que orquestra o OCR e o PLN simulados[cite: 32].
    * [cite_start]Garantir a exclusão dos arquivos temporários logo após o processamento em memória, cumprindo o requisito de não armazenamento e diretrizes da LGPD (RNF02)[cite: 42].
* **Teste da Etapa:**
    * [cite_start]Enviar um arquivo PDF ou imagem fictícia via cliente HTTP para a rota `/api/documents/simplify`[cite: 37].
    * Validar se o JSON retornado contém o texto original e as partes simplificadas.

---

## Fase 4: Interface de Usuário e Navegação (Frontend)
[cite_start]**Objetivo:** Construir as telas do aplicativo com dados falsos criados diretamente no frontend, focando na acessibilidade cognitiva (RNF03)[cite: 43].

* **Implementação (View):**
    * **Tela de Upload:** Interface para selecionar arquivos PDF ou imagens.
    * **Tela de Resultado:** Exibição do texto processado.
    * [cite_start]**Componente Modular:** Criar palavras clicáveis no texto que abrem janelas flutuantes com as explicações detalhadas[cite: 48].
* **Mocks de Frontend:**
    * Criar um arquivo `mockData.js` no React Native com um JSON idêntico ao que o backend retornará no futuro.
    * Conectar a Tela de Resultado a este arquivo.
* **Teste da Etapa:**
    * Navegar pelo aplicativo, clicar nos botões de upload (simulado) e interagir com as janelas flutuantes utilizando os dados estáticos. Garantir que a usabilidade seja fluida.

---

## Fase 5: Integração Completa (Backend + Frontend)
**Objetivo:** Conectar o React Native à API do Spring Boot, substituindo os dados estáticos do frontend pelos mocks servidos pelo backend.

* **Implementação:**
    * Configurar a requisição HTTP no React Native para consumir a rota `/api/documents/simplify`.
    * [cite_start]Tratar estados de carregamento (Loading spinners) durante o envio e recebimento do arquivo, pois o processamento das traduções deve ocorrer em tempo real para garantir a usabilidade (RNF01)[cite: 41].
* **Teste da Etapa:**
    * Teste de Ponta a Ponta (End-to-End). O usuário envia um arquivo pela interface do React Native, o Spring Boot recebe, processa com o `MockOcrService` e `MockNlpService`, e o React Native renderiza as janelas flutuantes com o JSON retornado.

---

## Fase 6: Substituição de Mocks pelas Implementações Reais
**Objetivo:** Trocar as simulações de IA por algoritmos ou ferramentas reais, finalizando o sistema.

* **Implementação:**
    * [cite_start]Criar o `RealOcrService` e o `RealNlpService` para integrar os modelos reais de extração de texto e linguagem natural[cite: 32].
    * Alterar a injeção de dependência no Spring Boot de `Mock` para `Real`.
* **Teste da Etapa:**
    * [cite_start]Realizar testes de usabilidade com jovens adultos, enviando contratos de adesão reais pelo aplicativo[cite: 50, 51].
    * [cite_start]Verificar se os usuários conseguem explicar o conteúdo do documento com suas próprias palavras após o uso da ferramenta, medindo o sucesso do letramento civil e financeiro assistido[cite: 1, 51].