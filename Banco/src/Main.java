import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Scanner lê o que a pessoa digita no console.
        Scanner scanner = new Scanner(System.in);

        System.out.println("==== BANCO DIGITAL ====");
       try{
           // Lê o nome do titular.
        System.out.println("Informe o nome do Titular");
        String titular = scanner.nextLine();
           // Lê o número da conta como texto e converte para int.
        System.out.println("Informe o número da conta");
        int numero = Integer.parseInt(scanner.nextLine());
           // Lê o depósito inicial usando o método lervalor,
           // que converte o texto para BigDecimal.
        System.out.println("Digite o deposito para criação da conta: R$ ");
        BigDecimal depositoInicial = lervalor(scanner);
           // Cria a conta com os dados informados.
           // O construtor de Conta pode validar esses dados e lançar exceções.
        Conta conta = new Conta(titular,numero,depositoInicial);
             // Cria o objeto que oferece as operações bancárias para essa conta.
        contaBancaria banco = new contaBancaria(conta);

        int opcao = -1;
           // Repete o menu até a pessoa escolher a opção 0.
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
                // Lê a opção como texto e tenta convertê-la para inteiro.
                opcao = Integer.parseInt(scanner.nextLine());
                // Executa uma ação de acordo com a opção escolhida.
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
                // Ocorre, por exemplo, se a pessoa digitar letras
                // onde o programa espera um número inteiro.
                System.out.println("Entrada inválida! Digite um número.");
            }catch (ArithmeticException e) {
                // Trata erros aritméticos, como um valor monetário
                // com precisão ou escala que não seja aceita.
                System.out.println("Valor monetário inválido.");
            }

        }while (opcao != 0);

      } catch (IllegalArgumentException | ArithmeticException e) {

        System.out.println(
                "Não foi possível criar a conta: " + e.getMessage()
        );

         } finally {
           // Fecha o Scanner ao terminar, inclusive se ocorrer uma exceção.
           scanner.close();
          }
      }


    private static BigDecimal lervalor(Scanner scanner) {

        String entrada = scanner.nextLine()
                .trim()
                .replace(",", ".");
        // Converte o texto, por exemplo "125.50", em BigDecimal.
        // Se o texto não representar um número válido,
        // será lançada NumberFormatException.
        return new BigDecimal(entrada);
    }


}