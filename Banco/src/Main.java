import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==== BANCO DIGITAL ====");
        try{
        System.out.println("Informe o nome do Titular");
        String titular = scanner.nextLine();

        System.out.println("Informe o número da conta");
        int numero = Integer.parseInt(scanner.nextLine());

        System.out.println("Digite o deposito para criação da conta: R$ ");
        BigDecimal depositoInicial = lervalor(scanner);

        Conta conta = new Conta(titular,numero,depositoInicial);

        contaBancaria banco = new contaBancaria(conta);

        int opcao = -1;

        do {
            System.out.println("\n===== MENU BANCÁRIO =====");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Consultar cheque especial");
            System.out.println("3 - Depositar dinheiro");
            System.out.println("4 - Sacar dinheiro");
            System.out.println("5 - Pagar boleto");
            System.out.println("6 - Verificar uso do cheque especial");
            System.out.println("0 - Sair");

            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao){
                    case 1:
                       banco.consultaSaldo();
                       break;
                    case 2:
                       banco.consultaChequeEspecial();
                       break;
                    case 3:
                         System.out.println("Valor do depósito: R$ ");
                         banco.depositar(lervalor(scanner));
                         break;
                    case 4:
                         System.out.println("Valor do saque: R$ ");
                         banco.sacar(lervalor(scanner));
                         break;
                    case 5:
                         System.out.println("Valordo boleto: R$ ");
                         banco.pagarBoleto(lervalor(scanner));
                         break;
                    case 6:
                         banco.verificaChequeEspecial();
                         break;
                    case 0:
                         System.out.println("Obrigado por utilizar nosso Banco!");
                         break;
                    default:
                         System.out.println("Opção inválida");
                }

            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Digite um número.");
            }catch (ArithmeticException e) {
                System.out.println("Valor monetário inválido.");
            }

        }while (opcao != 0);

      } catch (IllegalArgumentException | ArithmeticException e) {

        System.out.println(
                "Não foi possível criar a conta: " + e.getMessage()
        );

         } finally {

           scanner.close();
          }
      }


    private static BigDecimal lervalor(Scanner scanner) {

        String entrada = scanner.nextLine()
                .trim()
                .replace(",", ".");

        return new BigDecimal(entrada);
    }


}