## 📋 Sobre o Projeto

O projeto foi construído do zero com uma arquitetura simples e interativa. Em vez de rodar scripts separados para cada questão, foi implementado um **Menu Principal** no console, permitindo que o usuário navegue entre os desafios e os execute quantas vezes quiser na mesma sessão.

## 📂 Estrutura de Arquivos

O projeto é composto por duas classes principais:

- `Main.java`: Ponto de entrada do programa. Contém o loop do menu interativo e gerencia as escolhas do usuário usando a classe `Scanner`.
- `Desafios.java`: Classe utilitária que concentra toda a lógica e os algoritmos de resolução para os 6 desafios propostos.

## 🎯 Desafios Resolvidos

1. **Impressão de Figura (Triângulo):** Algoritmo que recebe uma altura (máximo 20) e imprime um triângulo retângulo feito de asteriscos (`*`).
2. **Retângulo e Diagonal:** Extensão do desafio 1 que imprime um quadrado/retângulo completo e, em seguida, apenas a sua diagonal superior direita.
3. **Verificador de Equilíbrio em Equação:** Utiliza a estrutura de dados **Pilha (Stack)** para verificar se os delimitadores de uma expressão matemática `()`, `[]` e `{}` foram abertos e fechados na ordem correta.
4. **Tokenização:** Algoritmo que recebe uma string simulando uma instrução (ex: `soma = 10 + 20 ;`), utiliza a função `split` para quebrá-la e categoriza cada parte (Identificador, Atribuição, Número, Operador, etc.).
5. **Conjuntos (União e Interseção):** Utiliza `ArrayList` para armazenar os conjuntos A e B, realizando as operações matemáticas de União e Interseção sem permitir elementos duplicados.
6. **Trava Lógica (Máquina de Estados):** Simula o comportamento de uma fechadura eletrônica. Utiliza uma variável de `estado` e uma estrutura `switch-case` para validar uma senha (1-2-3) caractere por caractere.

## 💻 Tecnologias Utilizadas

- **Linguagem:** Java (JDK 8 ou superior)
- **Estruturas de Dados:** `Stack`, `ArrayList`, `Arrays`
- **Controle de Fluxo:** `for`, `switch-case`, `while`
