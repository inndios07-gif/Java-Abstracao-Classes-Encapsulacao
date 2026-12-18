public class Controladores {

    private final Carro carro;

    public Controladores (Carro carro){
        this.carro = carro;
    }

    public void ligar(){
        carro.ligarCarro();
    }

    public void desligar(){
        carro.desligarCarro();
    }

    public void acelerar(){
        carro.acelerarCarro();
    }

    public void verificarVelocidade() {
        carro.velocidadeCarro();
    }
    public void diminuirVelocidade() {
        carro.diminuirCarro();
    }
    public void virarEsquerda() {
        carro.direcaoCarro("esquerda");
    }

    public void virarDireita() {
        carro.direcaoCarro("direita");
    }

    public void passaMarcha(int marcha){
        carro.marchaCarro(marcha);
    }
}
