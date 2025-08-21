# Sistema de Gerenciamento de Notas e Frequência

Este projeto é um sistema para gerenciamento de notas e frequência de alunos, composto por um frontend em React e um backend em Java.

## Sumário

- [Descrição](#descrição)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Como Executar](#como-executar)
  - [Frontend](#frontend)
  - [Backend](#backend)
- [Funcionalidades](#funcionalidades)
- [Estrutura do Projeto](#estrutura-do-projeto)
- [Observação](#observação)

---

## Descrição

A ideia do projeto era de desenvolver um sistema aonde seria possível fazer o cadastro de alunos com suas notas e frequência em 5 disciplinas. É também possível ter acesso a informações a cerca de alunos com desempenho acima da média e frequência insuficiente.

## Tecnologias Utilizadas

### Frontend

- [React](https://reactjs.org/) (TypeScript)
- [Create React App](https://create-react-app.dev/)
- CSS

### Backend

- Java 17
- [Lombok](https://projectlombok.org/)
- Maven

## Como Executar

### Frontend

1. Acesse a pasta `frontend`:
   ```sh
   cd frontend
   ```
2. Instale as dependências:
   ```sh
   npm install
   ```
3. Inicie o servidor de desenvolvimento:
   ```sh
   npm start
   ```
4. Acesse [http://localhost:3000](http://localhost:3000) no navegador.

### Backend

1. Acesse a pasta `backend_java`:
   ```sh
   cd backend_java
   ```
2. Compile o projeto com Maven:
   ```sh
   mvn clean install
   ```
3. Execute a aplicação:
   ```sh
   mvn exec:java "-Dexec.mainClass=com.turma.Main"
   ```
   > Certifique-se de ter o Java 17+ e o Maven instalados.

## Funcionalidades

- Cadastro de alunos com nome, notas (D1 a D5) e frequência.
- Cálculo automático da média das notas.
- Exibição de alunos com frequência abaixo de 75%.
- Exibição de alunos com média acima da média da turma.
- Visualização da média da turma por disciplina.

## Estrutura do Projeto

```
Desafio/
├── backend_java/
│   ├── pom.xml
│   └── src/
│       └── main/java/com/turma/
│           ├── Main.java
│           ├── SchoolClass.java
│           └── Student.java
├── frontend/
│   ├── package.json
│   ├── tsconfig.json
│   └── src/
│       ├── App.tsx
│       ├── App.css
│       └── ...
└── README.md
```

## Observação
O projeto não aprensenta um funcionamento correto, pois não foi realizada a integração entre o front-end com o back-end, mas isoladamete ambas as aplicações apresentam o comportamento esperado