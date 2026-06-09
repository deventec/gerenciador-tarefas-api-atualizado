#Guia de Uso:

# Gerenciador de Tarefas API: Versão 1

API RESTful desenvolvida em Spring Boot para o gerenciamento de tarefas pessoais, implementando as operações básicas de CRUD via métodos HTTP.

# Base URL
`http://localhost:8081/api/tarefas`

#Endpoints

#####| Método HTTP | Endpoint | Descrição | Status de Sucesso | Status de Falha |


| **GET** | `/` | Retorna a lista de todas as tarefas cadastradas. | `200 OK` | N/A |

| **POST** | `/` | Cria uma nova tarefa. Requer JSON no corpo. | `201 Created` | `400 Bad Request` |

| **PUT** | `/{id}` | Atualiza uma tarefa existente pelo ID. Requer JSON. | `200 OK` | `404 Not Found` |

| **DELETE**| `/{id}` | Deleta uma tarefa existente pelo ID. | `204 No Content` | `404 Not Found` |

# Teste da API

Utilize ferramentas como `Insomnia, Postman` ou qualquer ferramenta da sua preferência para testar cada método HTTP.

# Exemplo de Corpo da Requisição (JSON para POST/PUT)
json

{
  "titulo": "String (Estudar Português)",
  
  "descricao": "String (Praticar Preposições)",
  
  "concluida": "Boolean (true)"
}

# Gerenciador de Tarefas API: Versão 2

API RESTful aprimorada em Spring Boot utilizando Arquitetura em Camadas (Controller -> Service -> Repository), DTOs para proteção de dados, validações automatizadas com Jakarta Validation e tratamento padronizado de erros baseados na RFC 7807.

# Base URL
`http://localhost:8081/api/tarefas`

---

##Compatibilidade e Integração (Sistemas Consumidores)

Por se tratar de uma **API RESTful padronizada que trafega dados estritamente em formato JSON**, este Gerenciador de Tarefas é universal. Isso significa que ele pode servir como o ecossistema de backend para qualquer tipo de aplicação, software ou framework moderno.

###Frameworks Web e Mobile (Frontend)

Você pode construir interfaces visuais completas e conectar a esta API utilizando:
* **Web:** React.js, Angular, Vue.js, Svelte, ou JavaScript Vanilla (puro utilizando Fetch API ou Axios).
* **Mobile:** Flutter, React Native, Kotlin (Android Nativo) ou Swift (iOS Nativo).

### Comunicação entre Backends (Microserviços)

Esta API pode se integrar ou receber dados de outros servidores desenvolvidos em:
* Node.js (Express/NestJS), Python (FastAPI/Django), PHP (Laravel), .NET (C#), Go, ou até mesmo outros microsserviços em Spring Boot.

###Ferramentas de Teste e Ferramental Científico

Perfeita para consumo imediato através de:
* **Clientes HTTP:** Insomnia, Postman, Bruno ou a extensão Thunder Client do VS Code.
* **Automação via CLI:** Utilitários de linha de comando como `curl` ou `HTTPie`.

#Endpoints

#####| Método HTTP | Endpoint | Descrição | Status de Sucesso | Status de Falha |


| **GET** | `/` | Retorna a lista completa de todas as tarefas cadastradas. | `200 OK` | N/A |

| **GET** | `/{id}` | Busca os detalhes de uma tarefa específica informando seu ID. | `200 OK` | `404 Not Found` |

| **POST** | `/` | Cadastra uma nova tarefa no sistema. Requer payload JSON válido. | `201 Created` | `400 Bad Request` |

| **PUT** | `/{id}` | Atualiza integralmente os dados de uma tarefa existente pelo ID. | `200 OK` | `400 Bad / 404 Not Found` |

| **DELETE**| `/{id}` | Remove permanentemente uma tarefa da base de dados pelo seu ID. | `204 No Content` | `404 Not Found` |

# Regras de Validação (Entrada)

* **titulo**: Obrigatório (`@NotBlank`), tamanho mínimo de 3 e máximo de 100 caracteres.

# Formato de Erro Padronizado (Exemplo 400 Bad Request)

Caso tente enviar uma requisição sem título ou menor que 3 caracteres, a API responderá com a estrutura descritiva abaixo:

json
{
  "type": "about:blank",
  
  "title": "Erro de Validação",
  
  "status": 400,
  
  "detail": "Campos inválidos ou ausentes no corpo da requisição.",
  
  "instance": "/api/tarefas",
  
  "timestamp": "2026-06-06T21:30:00Z",
  
  "erros": {
    "titulo": "O título deve conter entre 3 e 100 caracteres."
  }
}

#Regras de Validação (Camada de Entrada)

A API utiliza o Jakarta Validation para interceptar payloads incorretos antes que alcancem as camadas internas do sistema:

titulo: Campo obrigatório (@NotBlank). Não pode ser nulo ou vazio e deve conter obrigatoriamente entre 3 e 100 caracteres (@Size).

descricao: Campo textual livre opcional.

concluida: Flag booleana (true ou false) para indicar o progresso da tarefa.

#Modelos de Payload (JSON)

### 1 Corpo de Requisição Padrão (POST / PUT)

Ao criar ou atualizar uma tarefa, envie o corpo estruturado no seguinte padrão:

JSON

{
  "titulo": "Estudar Língua Portuguesa",
  
  "descricao": "Praticar regras de preposições e crase para o concurso.",
  
  "concluida": false
}

### 2 Tratamento Avançado de Erros (Padrão RFC 7807)

Caso ocorra uma falha de validação (por exemplo, enviar um título com menos de 3 caracteres ou em branco), a API interceptará globalmente o erro e responderá com uma estrutura limpa e sem rastros de pilha (stacktrace):

JSON

{
  "type": "about:blank",
  
  "title": "Erro de Validação",
  
  "status": 400,
  
  "detail": "Campos inválidos ou ausentes no corpo da requisição.",
  
  "instance": "/api/tarefas",
  
  "timestamp": "2026-06-06T21:30:00Z",
  
  "erros": {
    "titulo": "O título deve conter entre 3 e 100 caracteres."
  }
}


##Banco de Dados em Memória:

Por utilizar o banco H2, você pode acessar o painel administrativo diretamente pelo navegador web enquanto a aplicação estiver rodando através de uma URL configurada no ambiente (/h2-console).

#### 1 Acessar pelo Navegador

Certifique-se de iniciar/reiniciar a sua aplicação Spring Boot.

Abra o seu navegador e digite o endereço:

`http://localhost:8081/h2-console`

#### 2 O Pulo do Gato: Preenchendo a Tela de Login

Quando a tela azul do H2 aparecer, o campo JDBC URL provavelmente virá preenchido com algo genérico como jdbc:h2:~/test. Se você deixar assim, não vai encontrar suas tabelas de tarefas!

Modifique os campos para ficarem exatamente assim:

* **Driver Class**: org.h2.Driver

* **JDBC URL**: jdbc:h2:mem:tarefasdb (Deve ser exatamente igual ao que você colocou no arquivo properties)

* **User Name**: sa

* **Password**: (Deixe em branco, apague o que estiver digitado)


# Nova Atualização da API de Tarefas Versão 3

Olá! Preparei está guia rápido para apresentar as novas melhorias da nova API de Gerenciamento de Tarefas Pessoais. Atualizei o sistema para torná-lo mais seguro, escalável e, acima de tudo, muito mais fácil de testar e integrar.

Aqui está tudo o que você precisa saber para começar a usar a nova versão.

####1 O Novo Endereço da API (Versionamento)

Para garantir que futuras atualizações não quebrem os aplicativos que já utilizam a nossa API, adicionamos um identificador de versão (v1) diretamente na URL.

A partir de agora, todas as suas requisições devem apontar para a nova rota base:

Como era: `http://localhost:8081/api/tarefas`

Como ficou: `http://localhost:8081/api/v1/tarefas`

Resumo dos Endpoints Atualizados:

| **Operação** | **Método HTTP** | **Nova URL v1** | **O que faz** |

| **Listar**   | GET | /api/v1/tarefas | Retorna todas as tarefas.|

| **Buscar**   | GET | /api/v1/tarefas/{id} | Busca uma tarefa específica por ID.|

| **Criar**    | POST| /api/v1/tarefas | Cadastra uma nova tarefa.|

| **Atualizar**| PUT | /api/v1/tarefas/{id} | Altera os dados de uma tarefa existente.| 

| **Deletar**  | DELETE| /api/v1/tarefas/{id} | Remove uma tarefa do sistema.| 


####2 Documentação Interativa (Diga adeus ao Postman!)

Esqueceu quais campos enviar no JSON ou quer testar a API sem abrir ferramentas externas? Agora temos o Swagger UI integrado. Ele gera uma página web automática onde você pode visualizar todos os endpoints e testá-los direto pelo navegador.

Como acessar:

Certifique-se de que a aplicação está rodando localmente.

Abra o seu navegador e acesse:

`http://localhost:8081/swagger-ui/index.html`

#####Como testar na tela do Swagger:

Clique no endpoint desejado (ex: POST /api/v1/tarefas).

Clique no botão "Try it out" (Testar) no canto direito.

Altere o JSON de exemplo com os dados que quiser e clique em "Execute".

O resultado da requisição e o código HTTP (201, 400, 404) vão aparecer logo abaixo!

####3 Entendendo as Novas Mensagens de Erro

Se você enviar algum dado incorreto ou tentar buscar uma tarefa que não existe, a API não vai mais "quebrar" em silêncio ou retornar códigos genéricos. Adotamos um padrão de mercado chamado Problem Details (RFC 7807).

Agora, as respostas de erro vêm em um formato JSON padronizado e super explicativo:

#####Exemplo 1: Se você esquecer o título da tarefa (Erro 400 - Validação)

JSON

{
  "title": "Erro de Validação",
  
  "status": 400,
  
  "detail": "Campos inválidos ou ausentes no corpo da requisição.",
  
  "timestamp": "2026-06-08T22:16:05Z",
  
  "erros": {
    "titulo": "O titulo da tarefa e obrigatorio."
  }
}

#####Exemplo 2: Se você buscar um ID que não existe (Erro 404 - Não Encontrado)

JSON

{
  "title": "Recurso Não Encontrado",
  
  "status": 404,
  
  "detail": "Tarefa com ID 999 não encontrada.",
  
  "timestamp": "2026-06-08T22:15:30Z"
}

Dica: Sempre verifique o campo "erros" ou "detail" na resposta para saber exatamente o que precisa ser corrigido na sua requisição!

####4 Banco de Dados e Console Local

Lembrando que o nosso banco de dados roda em memória (H2 Database) para facilitar o desenvolvimento. Se quiser dar uma espiada visual nas tabelas e registros de tarefas salvos, você pode acessar o painel do banco:

URL do Console: `http://localhost:8081/h2-console`

JDBC URL: jdbc:h2:mem:tarefasdb

Usuário: sa / Senha: (em branco)

####Estruturação de Projetos:

O código encontra-se desacoplado em pacotes semânticos claros (controller, dto, service, model, repository, exception), garantindo manutenibilidade e isolamento de responsabilidades.

####Versionamento de APIs:

Foi adotada a estratégia de Versionamento por URL (Path-based versioning), alterando a rota base para /api/v1/tarefas.Essa estratégia é altamente recomendada por ser explícita, cacheável pelo navegador e de fácil leitura para desenvolvedores integradores.

####Tratamento de Erros e Exceções:

Centralizado através da anotação @RestControllerAdvice. Faz o uso do padrão da especificação RFC 7807 (Problem Details for HTTP APIs) nativo do Spring 3, entregando payloads legíveis para o cliente tanto em erros de validação do cliente (400) quanto em falhas internas (500).

####Documentação de APIs:

Integrada com a biblioteca Springdoc OpenAPI. Uma vez que a aplicação estiver rodando (mvn spring-boot:run), a documentação interativa e os exemplos de uso poderão ser acessados diretamente através do endereço:

`http://localhost:8081/swagger-ui/index.html`

###Evidências de Conformidade com as Instruções do Exercício

A tabela abaixo correlaciona as exigências feitas no enunciado da atividade prática com as respectivas implementações entregues neste código-fonte:

#####| Item Solicitado no Enunciado | Implementação Prática Entregue | Evidência no Código |


| **1. Estruturação de Projetos** | Separação física e semântica de responsabilidades em 6 pacotes isolados. | Divisão em pacotes: `controller`, `dto`, `exception`, `model`, `repository`, `service`. |

| **2. Versionamento de APIs** | Implementação de versionamento explícito via URL utilizando caminhos segmentados (`/v1/`). | Modificação da anotação `@RequestMapping("/api/v1/tarefas")` em `TarefaController.java`. |

| **3. Tratamento de Erros** | Respostas padronizadas via RFC 7807 `ProblemDetail` com mensagens legíveis e sem exposição de stacktrace interno. | Adicionados handlers para `ResourceNotFoundException`, `MethodArgumentNotValidException` e um fallback global para `Exception.class`. |

| **4. Documentação de APIs** | Integração total com Swagger-UI por meio da especificação OpenAPI 3. | Inclusão de metadados ricos em todos os métodos públicos expostos via anotações `@Operation` e `@ApiResponse`. |