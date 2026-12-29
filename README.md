# Support-IT

## 📌 Sobre o projeto

O projeto Support-IT é um sistema e aplicação web com a finalidade de propor aos usuários uma interface que auxilie na resolução de problemas de tecnologia solicitando ajuda a técnicos especializados através de requisições.

## 📋 Pré-requisitos

Para executar o projeto em ambiente de desenvolvimento, é necessário ter instalado:

- [Java JDK 17](https://www.oracle.com/java/technologies/downloads/)
- [Node.js](https://nodejs.org/)
- [Apache NetBeans](https://netbeans.apache.org/) (recomendado para o backend).
- [Visual Studio Code](https://code.visualstudio.com/) (recomendado para o frontend).
- MariaDB.

## 🔧 Instalação

### 1. Clonar o repositório

```bash
git clone https://github.com/Guiluizfranco/Support-IT.git
```

Entre na pasta do projeto:

```bash
cd Support-IT
```

### 2. Configuração do Backend

Abra a pasta do backend no Apache NetBeans ou no editor de sua preferência.

Configure as propriedades de conexão com o banco de dados no arquivo `application.properties`, localizado em `src/main/resources`.

Configure as informações necessárias, como endereço do banco, nome do banco, usuário e senha.

Depois, execute a aplicação Spring Boot.

### 3. Configuração do Frontend

Abra a pasta do frontend no Visual Studio Code.

Instale as dependências:

```bash
npm install
```

Inicie o servidor de desenvolvimento:

```bash
npm run dev
```

Após iniciar, acesse o endereço disponibilizado pelo Vite no terminal.

## ⚙️ Tecnologias utilizadas

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven

### Frontend
- JavaScript
- React
- HTML5
- CSS3
- Vite

### Ferramentas de desenvolvimento
- Apache NetBeans
- Visual Studio Code
- Git e GitHub

## 📁 Estrutura do projeto

```text
Support-IT/
│
├── back-end/
│   └── ...
│
├── frontend/
│   └── ...
│
└── README.md
```


## 👨‍💻 Autor

Desenvolvido como projeto de estudo e prática de desenvolvimento web, utilizando tecnologias Java e JavaScript.
Guilherme Luiz Franco
