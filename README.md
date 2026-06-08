# Gerenciador de Tarefas API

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

# Gerenciador de Tarefas API: Atualizado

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