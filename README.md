# Exercício: Loja de Produtos com Carrinho (POO)

Este projeto é uma atividade prática do curso **Full Stack** da **EBAC (Escola Britânica de Artes Criativas e Tecnologia)**.

O objetivo é praticar conceitos de POO, Coleções (Lists e Maps) e tratamento de entrada do usuário para simular um sistema de e-commerce simples.

## Descrição da Tarefa

O programa simula uma loja online com 5 produtos fixos e permite ao usuário adicionar múltiplos itens (e múltiplas quantidades) ao carrinho antes de finalizar a compra.

### 1. `Produto.java` (O Molde / POJO)

* Define a classe `Produto` com atributos privados `nome` (String) e `preco` (double).
* Possui um construtor e métodos `get` para acesso aos dados (Encapsulamento).

### 2. `Loja.java` (O Programa Principal)

Esta classe contém o método `main()` e toda a lógica da aplicação:
1.  **Catálogo:** Um `List<Produto>` é criado para servir como o catálogo da loja.
2.  **Carrinho:** Um `List<Produto>` é criado para servir como o carrinho de compras do usuário.
3.  **Menu de Compras:** O programa entra em um loop `do-while` que:
    * Exibe todos os produtos do catálogo com seus preços e um índice (1-5).
    * Exibe a opção "0 - Finalizar compra".
    * **Tratamento de Erros:** Utiliza `try-catch (NumberFormatException)` para garantir que o usuário digite apenas números.
4.  **Adicionar ao Carrinho:**
    * Se o usuário escolhe um produto (1-5), o programa pergunta a **quantidade**.
    * A quantidade também é validada (deve ser > 0).
    * O programa usa um loop `for` para adicionar o objeto `Produto` ao `carrinho` o número de vezes da quantidade. (Ex: 3 TVs -> o objeto `Televisao` é adicionado 3 vezes à lista).
5.  **Finalizar Compra:**
    * Quando o usuário digita 0, o loop é interrompido.
    * O programa verifica se o carrinho não está vazio.
    * **Resumo da Compra:** Para exibir um resumo limpo (ex: "3x Televisão"), o programa usa um `HashMap<String, Integer>` para contar as ocorrências de cada produto no carrinho.
    * **Cálculo Total:** O programa percorre a lista `carrinho` uma última vez, somando o `preco` de cada item para obter o `precoFinal`.
    * O resumo da compra e o valor total são exibidos no console.

## Conceitos Praticados

* **POO (OOP):** Separação de responsabilidades entre a classe de dados (`Produto`) e a classe de lógica (`Loja`).
* **Coleções (`List` e `Map`):**
    * `ArrayList`: Usada como um "vetor" dinâmico para o catálogo e o carrinho.
    * `HashMap`: Usada para o desafio de *contar* os itens do carrinho e exibir um resumo. Este é um padrão de design muito comum.
* **Tratamento de Exceções (`try-catch`):** Para lidar com entradas inválidas do usuário (`Integer.parseInt`) e evitar que o programa quebre.
* **Formatação de Saída:** Uso de `System.out.printf` e `Locale` para exibir valores monetários (R$ XX.XX).

## Como Executar
Este projeto contém duas classes. Para rodar o programa, execute o método `main()` da classe `Loja.java`.