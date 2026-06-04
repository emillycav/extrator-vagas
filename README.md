# 🤖 Analisador de Currículos com IA (Google Gemini)

Um agente inteligente construído em Java que automatiza a análise de vagas de tecnologia. O sistema simula a busca por uma oportunidade e consome a API do Google Gemini para cruzar os requisitos da vaga com o currículo do candidato, retornando dicas práticas de melhoria e palavras-chave.

## 🚀 Funcionalidades

* **Descoberta Automática de Modelos:** O sistema bate na API do Google e identifica dinamicamente qual é a versão mais recente e veloz do modelo Gemini disponível para uso.
* **Leitura de Arquivos Locais:** Processamento automático do arquivo `curriculo.txt` do usuário usando a biblioteca `java.nio.file`.
* **Geração de Prompt Contextualizado:** Integração estruturada via JSON rigoroso para instruir a IA a agir como uma recrutadora sênior de TI.
* **Segurança de Credenciais:** Arquitetura pensada para não expor a chave de API (`.gitignore` configurado).

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java 11+
* **Gerenciador de Dependências:** Maven
* **Integração HTTP:** `java.net.http.HttpClient` (Nativo do Java)
* **Manipulação JSON:** Biblioteca `org.json`
* **Inteligência Artificial:** API REST do Google AI Studio (Modelos da família Gemini Flash)
