#  Sistema de Clientes e Pedidos

Aplicação Java com CRUD completo para **Clientes** e **Pedidos**, integração com banco de dados MySQL e consulta automática de endereço via API pública **ViaCEP**.

---

##  Tecnologias utilizadas

- Java 17
- Maven 3.8+
- MySQL 8
- JDBC (java.sql)
- OkHttp 4.12 (requisições HTTP)
- Gson 2.10 (parsing de JSON)
- dotenv-java 3.0 (variáveis de ambiente)

---

##  Funcionalidades

- Cadastro, listagem, atualização e remoção de **Clientes**
- Cadastro, listagem, atualização e remoção de **Pedidos** vinculados a clientes
- Busca automática de endereço pelo CEP usando a API **ViaCEP**
- Menu interativo no terminal com validação de entradas

---

##  Pré-requisitos

Antes de rodar o projeto, você precisa ter instalado:

- [Java 17+](https://www.oracle.com/java/technologies/downloads/)
- [Maven 3.8+](https://maven.apache.org/download.cgi)
- [MySQL 8+](https://dev.mysql.com/downloads/)

---

##  Configuração do Banco de Dados

1. Acesse o MySQL e execute os comandos abaixo:

```sql
CREATE DATABASE cliente_pedidos;
USE cliente_pedidos;

CREATE TABLE clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    cep VARCHAR(9),
    endereco VARCHAR(200),
    cidade VARCHAR(100),
    uf VARCHAR(2)
);

CREATE TABLE pedidos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    descricao VARCHAR(200) NOT NULL,
    valor DECIMAL(10,2) NOT NULL,
    data_pedido DATE NOT NULL,
    cliente_id INT NOT NULL,
    FOREIGN KEY (cliente_id) REFERENCES clientes(id)
);
```

---

## Configuração das Variáveis de Ambiente

1. Na raiz do projeto, copie o arquivo de exemplo:

```bash
cp .env.example .env
```

2. Abra o `.env` e preencha com suas credenciais:

```
DB_URL=jdbc:mysql://localhost:3306/cliente_pedidos
DB_USER=root
DB_PASSWORD=suasenha
```

> ⚠️ O arquivo `.env` nunca deve ser commitado. Ele já está no `.gitignore`.

---

##  Como rodar o projeto

### 1. Clone o repositório

```bash
git clone https://github.com/seu-usuario/cliente-pedidos.git
cd cliente-pedidos
```

### 2. Configure o banco e o `.env` conforme as seções acima

### 3. Compile o projeto

```bash
mvn compile
```

### 4. Execute o projeto

```bash
mvn exec:java -Dexec.mainClass="com.seuprojeto.Main"
```

---

##  Estrutura do Projeto

```
cliente-pedidos/
├── pom.xml
├── .env.example
├── README.md
└── src/main/java/com/seuprojeto/
    ├── Main.java
    ├── config/
    │   └── DatabaseConfig.java
    ├── model/
    │   ├── Cliente.java
    │   └── Pedido.java
    ├── repository/
    │   ├── ClienteRepository.java
    │   └── PedidoRepository.java
    ├── service/
    │   ├── ClienteService.java
    │   ├── PedidoService.java
    │   └── ViaCepService.java
    └── menu/
        └── MenuPrincipal.java
```

---

##  Autor

Feito por **Seu Nome** — [github.com/seu-usuario](https://github.com/seu-usuario)