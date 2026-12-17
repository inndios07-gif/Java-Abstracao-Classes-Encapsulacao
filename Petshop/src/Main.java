import java.util.Scanner;

public class Main {

    private final static Scanner scanner = new Scanner(System.in);

    private final static PetBanho petbanho = new PetBanho();

    public static void main(String[] args) {
       scanner.useDelimiter("\\n");
       var opcao = -1;

       do{
         System.out.println("==== Escolha uma das Opções====");
         System.out.println("1 - Dar banho no pet");
         System.out.println("2 - Abastecer a máquina com água");
         System.out.println("3 - Abastecer a máquina com shampoo");
         System.out.println("4 - Verificar água na máquina");
         System.out.println("5 - Verificar shampoo na máquina");
         System.out.println("6 - Verificar se tem pet no banho");
         System.out.println("7 - Colocar pet na máquina");
         System.out.println("8 - Retirar pet da máquina");
         System.out.println("9 - Limpar a máquina");
         System.out.println("0 - Sair");

         opcao= scanner.nextInt();

         switch ((opcao)){
             case 1 -> petbanho.tomarbanho();
             case 2 -> setAgua();
             case 3 -> setShampoo();
             case 4 -> verifyAgua();
             case 5 -> verifyShampoo();
             case 6 -> checkIftempetNaMaquina();
             case 7 -> setPetInPetMachine();
             case 8 -> petbanho.tirarPet();
             case 9 -> petbanho.limpar();
             case 0 -> System.exit(0);
             default ->  System.out.println("Opção Inválida");
         }

       }while (true);
    }

    private static void setAgua(){
        System.out.println("Tentando colocar água na máquina");
        petbanho.addagua();
    }

    private static void setShampoo(){
        System.out.println("Tentando colocar shampoo na máquina");
        petbanho.addshampoo();
    }

    private static void verifyAgua() {
        var amout = petbanho.getAgua();
        System.out.println("A máquina está no momento com " + amout + " Litro(s) de água");
    }
    private static void verifyShampoo() {
        var amout = petbanho.getShampoo();
        System.out.println("A máquina está no momento com " + amout + " Litro(s) de shampoo");
    }

    private static void checkIftempetNaMaquina() {
        var tempet = petbanho.temPet();
        System.out.println(tempet ? "Tem pet na máquina" : "Não tem pet na máquina");
    }

    public static void setPetInPetMachine(){
        var name="";
        while(name == null || name.isEmpty()) {
            System.out.println("Informe o nome do pet");
            name = scanner.next();
        }
        var pet = new Pet(name);
        petbanho.setPet(pet);
        System.out.println("O pet " + pet.getName() + " foi colocado na máquina");
    }
}