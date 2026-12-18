import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Carro carro = new Carro();
        Controladores controle = new Controladores(carro);

        int opcao = -1;
        do {

            System.out.println("\n===== MENU DO CARRO =====");

            System.out.println("1 - Ligar");
            System.out.println("2 - Desligar");
            System.out.println("3 - Acelerar");
            System.out.println("4 - Diminuir velocidade");
            System.out.println("5 - Virar esquerda");
            System.out.println("6 - Virar direita");
            System.out.println("7 - Verificar velocidade");
            System.out.println("8 - Passar marcha");
            System.out.println("0 - Sair");

            System.out.print("Escolha: \n");

            if (!scanner.hasNextInt()) {
                System.out.println("Digite um número válido!");
                scanner.nextLine();
                continue;
            }

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    controle.ligar();
                    break;

                case 2:
                    controle.desligar();
                    break;
                case 3:
                    controle.acelerar();
                    break;
                case 4:
                    controle.diminuirVelocidade();
                    break;
                case 5:
                    controle.virarEsquerda();
                    break;
                case 6:
                    controle.virarDireita();
                    break;
                case 7:
                    controle.verificarVelocidade();
                    break;
                case 8:
                    System.out.print("Digite a marcha (0 a 6): ");

                    if (scanner.hasNextInt()) {
                        int marcha = scanner.nextInt();
                        controle.passaMarcha(marcha);
                    } else {
                        System.out.println("Marcha inválida!");
                        scanner.nextLine();
                    }
                    break;
                case 0:
                    System.out.println("Programa encerrado!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}