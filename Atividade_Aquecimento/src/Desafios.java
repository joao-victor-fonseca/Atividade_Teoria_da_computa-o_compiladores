import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

public class Desafios {

    public static void executarDesafio1(Scanner scanner) {
        System.out.print("Digite a altura da figura (máximo 20): ");
        int n = scanner.nextInt();
        if (n > 20) n = 20;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void executarDesafio2(Scanner scanner) {
        System.out.print("Digite o tamanho (máximo 20): ");
        int n = scanner.nextInt();
        if (n > 20) n = 20;

        System.out.println("\nRetângulo completo:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("\nDiagonal superior direita:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j >= i) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    public static void executarDesafio3() {
        String expressao = "(a + [b * c] - {d / e})";
        System.out.println("Expressão analisada: " + expressao);

        Stack<Character> pilha = new Stack<>();
        boolean valido = true;

        for (char c : expressao.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                pilha.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (pilha.isEmpty()) {
                    valido = false;
                    break;
                }
                char topo = pilha.pop();
                if ((c == ')' && topo != '(') ||
                        (c == ']' && topo != '[') ||
                        (c == '}' && topo != '{')) {
                    valido = false;
                    break;
                }
            }
        }

        if (valido && pilha.isEmpty()) {
            System.out.println("Resultado: Os delimitadores estão corretos!");
        } else {
            System.out.println("Resultado: Erro! Delimitadores incorretos.");
        }
    }

    public static void executarDesafio4() {
        String input = "soma = 10 + 20 ;";
        System.out.println("String original: " + input + "\n");
        String[] tokens = input.split(" ");

        for (String token : tokens) {
            if (token.equals("soma")) {
                System.out.println("• " + token + " -> Identificador");
            } else if (token.equals("=")) {
                System.out.println("• " + token + " -> atribuição");
            } else if (token.equals("+")) {
                System.out.println("• " + token + " -> Operador");
            } else if (token.equals(";")) {
                System.out.println("• " + token + " -> Fim de instrução");
            } else if (token.matches("\\d+")) {
                System.out.println("• " + token + " -> Número");
            }
        }
    }

    public static void executarDesafio5() {
        ArrayList<Integer> A = new ArrayList<>(Arrays.asList(1, 2, 3));
        ArrayList<Integer> B = new ArrayList<>(Arrays.asList(2, 3, 4));

        ArrayList<Integer> uniao = new ArrayList<>(A);
        for (Integer num : B) {
            if (!uniao.contains(num)) uniao.add(num);
        }

        ArrayList<Integer> intersecao = new ArrayList<>();
        for (Integer num : A) {
            if (B.contains(num)) intersecao.add(num);
        }

        System.out.println("Conjunto A = " + A);
        System.out.println("Conjunto B = " + B);
        System.out.println("• União: " + uniao);
        System.out.println("• Interseção: " + intersecao);
    }

    public static void executarDesafio6() {
        String entrada = "1-2-3";
        System.out.println("Testando a senha: " + entrada);
        String[] caracteres = entrada.split("-");
        int estado = 0;

        for (String c : caracteres) {
            switch (estado) {
                case 0:
                    if (c.equals("1")) estado = 1;
                    else estado = 0;
                    break;
                case 1:
                    if (c.equals("2")) estado = 2;
                    else estado = 0;
                    break;
                case 2:
                    if (c.equals("3")) estado = 3;
                    else estado = 0;
                    break;
            }
        }

        if (estado == 3) {
            System.out.println("Resultado: Acesso concedido!");
        } else {
            System.out.println("Resultado: Acesso Negado!");
        }
    }
}