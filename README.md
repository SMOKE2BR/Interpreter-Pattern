# Interpreter Pattern - Java

Este projeto demonstra o uso do **padrão de projeto Interpreter** em Java, aplicado a um sistema de cálculo de descontos e operações matemáticas.

## 📌 Estrutura



  ***DIAGRAMA DE CLASSES***

  
<img width="4154" height="2665" alt="603111032-0b959e68-e47a-47ba-826e-8c23eb1687da" src="https://github.com/user-attachments/assets/71335d03-4861-4d0a-ad80-aa92e1cb0d12" />


- **Interface**
  - `ExpressaoDesconto` → define o método `interpretar()` para qualquer expressão.

- **Classes concretas**
  - `Valor` → encapsula um valor numérico.
  - `Soma` → operação de adição.
  - `Subtracao` → operação de subtração.
  - `Multiplicacao` → operação de multiplicação.
  - `Divisao` → operação de divisão.

- **Interpretador**
  - `InterpretadorDesconto` → avalia uma expressão final de desconto.

- **Classe de domínio**
  - `Produto` → representa um produto com preço e método para calcular desconto.

- **Classe de execução**
  - `Main` → demonstra o uso do interpretador e das operações matemáticas.

## 🚀 Como executar

1. Abra o projeto no **IntelliJ IDEA**.
2. Certifique-se de que os arquivos estão em `src/interpreter`.
3. Execute a classe `Main`.

## 💻 Saída esperada

Produto: Notebook
Preço original: R$3000.0
Preço com desconto de 10.0%: R$2700.0
Soma: 8.0
Subtração: 6.0
Multiplicação: 12.0
Divisão: 4.0


## 🎯 Objetivo

O padrão **Interpreter** define uma representação para a gramática de uma linguagem e um interpretador para avaliar sentenças dessa linguagem.  
Neste exemplo, diferentes operações matemáticas são encapsuladas em classes (`Soma`, `Subtracao`, `Multiplicacao`, `Divisao`), permitindo interpretar expressões de forma flexível. O `Produto` utiliza essa lógica para calcular preços com desconto.
