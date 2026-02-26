import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        System.out.println("Bem-vindo(a) à Atividade de Aquecimento (TeCC 2026)!");

        while (opcao != 0) {
            System.out.println("\n=================================");
            System.out.println("      MENU DE DESAFIOS");
            System.out.println("=================================");
            System.out.println("1 - Desafio 1 (Imprimir Figura)");
            System.out.println("2 - Desafio 2 (Retângulo e Diagonal)");
            System.out.println("3 - Desafio 3 (Verificador de Equilíbrio)");
            System.out.println("4 - Desafio 4 (Tokenização)");
            System.out.println("5 - Desafio 5 (Conjuntos)");
            System.out.println("6 - Desafio 6 (Trava Lógica)");
            System.out.println("0 - Sair do programa");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            System.out.println("---------------------------------");

            switch (opcao) {
                case 1:
                    Desafios.executarDesafio1(scanner);
                    break;
                case 2:
                    Desafios.executarDesafio2(scanner);
                    break;
                case 3:
                    Desafios.executarDesafio3();
                    break;
                case 4:
                    Desafios.executarDesafio4();
                    break;
                case 5:
                    Desafios.executarDesafio5();
                    break;
                case 6:
                    Desafios.executarDesafio6();
                    break;
                case 0:
                    System.out.println("Encerrando o programa. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }

        scanner.close();
    }
}