# Exercícios Iniciais de POO

Este projeto é uma coleção de exercícios básicos de Programação Orientada a Objetos (POO) desenvolvidos em Java. A aplicação é executada no terminal e apresenta um menu com diferentes atividades simples, como cálculos matemáticos, conversões de temperatura e leitura de dados de entrada.

O objetivo principal é praticar lógica de programação, entrada/saída de dados, uso de métodos e estrutura de controle em Java.

## 📌 Sobre o projeto

O programa oferece um menu com as seguintes atividades:

1. Calculadora de descontos
2. Calculadora de salários mínimos
3. Cálculo de média
4. Conversão de Celsius para Fahrenheit
5. Calculadora de volume
6. Exibição dos enunciados dos exercícios

Além disso, o código foi organizado em métodos, facilitando a leitura e a manutenção.

## 🧩 Tecnologias usadas

- Java
- Maven
- Netbeans

## 🏗️ Estrutura do projeto

```text
ExerciciosIniciais/
├── src/
│   └── main/
│       └── java/
│           └── yuridev/
│               └── tech/
│                   └── exerciciosiniciais/
│                       └── ExerciciosIniciais.java
├── pom.xml
├── README.md
└── target/
```

## ▶️ Como executar

### Pré-requisitos

- Java JDK 25
- Maven instalado

### Passos

1. Abra o terminal na pasta do projeto.
2. Compile o projeto:

```bash
mvn compile
```

3. Execute a aplicação:

```bash
mvn exec:java -Dexec.mainClass=yuridev.tech.exerciciosiniciais.ExerciciosIniciais
```

Ou, se preferir, execute diretamente pela sua IDE Java.

## 🧠 Como funciona

Ao iniciar o programa, aparece um menu no console com as opções disponíveis. O usuário escolhe o exercício desejado e o programa solicita os dados necessários para realizar o cálculo ou mostrar o enunciado correspondente.

## 📚 Exercícios incluídos

- Desconto de 9% em um produto
- Conversão de salário para quantidade de salários mínimos
- Cálculo da média entre dois valores
- Conversão de temperatura em °C para °F
- Cálculo do volume de uma lata usando a fórmula de volume do cilindro

## ✅ Observações

Este é um projeto simples, ideal para quem está começando na linguagem Java e em POO. Ele pode servir como base para estudo, revisão de conceitos básicos e compartilhamento com colegas de turma.

