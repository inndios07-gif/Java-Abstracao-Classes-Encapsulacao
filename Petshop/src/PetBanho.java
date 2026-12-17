public class PetBanho {

    private boolean clean = true;

    private int agua = 30;

    private int shampoo = 10;

    private Pet pet;

    public void tomarbanho(){
        if(this.pet == null){
            System.out.println("Coloque p pet na máquina para iniciar o banho");
            return;
        }
        this.agua -= 10;
        this.shampoo -= 2;
        pet.setClean(true);
        System.out.println("O pedt " + pet.getName() + " está limpo");
    }
    public void addagua(){
        if (agua == 30){
          System.out.println("A Capacidade de água da máquina está no máximo");
          return;
        }

        agua += 2;
    }

    public void addshampoo(){
        if (shampoo == 10){
            System.out.println("A Capacidade de shampoo da máquina está no máximo");
            return;
        }

        shampoo += 2;
    }

    public int getAgua() {
        return agua;
    }

    public int getShampoo() {
        return shampoo;
    }

    public boolean temPet(){
        return pet != null;
    }

    public void setPet(Pet pet) {
        if(!this.clean){
            return;
        }
        if(temPet()){
            System.out.println("O Pet " + this.pet.getName() + " está na máquina neste momento.");
        }

        this.pet = pet;
    }

    public void tirarPet(){
        this.clean = this.pet.isClean();
        System.out.println("A máquina está suja, para colocar o pet é necessário limpa-la");
        this.pet = null;
    }

    public void limpar(){
        this.agua -= 10;
        this.shampoo -= 2;
        System.out.println("A máquina está limpa.");
    }
}
