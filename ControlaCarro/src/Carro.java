public class Carro {

    private boolean ligado;
    private int velocidade;
    private int marcha;

    public Carro(){
       this.ligado = false;
       this.velocidade = 0;
       this.marcha = 0;
      }

      public void ligarCarro(){
        if (ligado){
            System.out.println("O carro já está ligado");
        } else{
            ligado=true;
            System.out.println("Carro ligado");
        }
    }

    public void desligarCarro(){
        if(!ligado){
            System.out.println("O carro já está desligado");
            return;
        }

        if(velocidade == 0 && marcha == 0){
            ligado= false;
            System.out.println("Carro desligado");
        }else {
            System.out.println("Primeiro pare o carro e coloque a marcha em ponto morto");
        }
    }

    public void acelerarCarro(){
        if(!ligado){
            System.out.println("O carro encontra-se desligado");
            return;
        }

        if(marcha == 0){
            System.out.println("O carro está em ponto morto");
        }

        int limite = marcha * 20;

        if(velocidade < limite && velocidade <120){
            velocidade++;
            System.out.println("Velocidade: " + velocidade + " km/h");
        }else{
            System.out.println("Troque para a próxima marcha");
        }
    }

    public void velocidadeCarro(){
        if(!ligado){
            System.out.println("O carro encontra-se desligado");
            return;
        }

        System.out.println("Velocidade atual: " + velocidade + " km/h");
    }

    public void marchaCarro(int novaMarcha){
        if(!ligado){
            System.out.println("O carro está desligado!");
            return;
        }

        if(novaMarcha < 0 || novaMarcha > 6){
            System.out.println("Marcha Inválida");
            return;
        }
        if(Math.abs(novaMarcha - marcha) !=1){
            System.out.println("Não é permitido pular marcha!");
            return;
        }

        if(novaMarcha == 0 || marcha == 0){
            if(velocidade != 0){
                System.out.println("Só pode trocar para ponto morto ou primeira" +
                        "a partir do ponto morto com velocidade zero!");
                return;
            }
        }else{
            int marchaMaior = Math.max(marcha, novaMarcha);

            int velocidadeTroca = (marchaMaior -1) * 20;

            if(velocidade != velocidadeTroca){
                System.out.println("Ainda não pode trocar de marcha");
                return;
            }
        }

        marcha = novaMarcha;

        System.out.println("Marcha atual: " + marcha);
    }

    public void diminuirCarro(){
        if(!ligado){
            System.out.println("Carro encontra-se desligado");
            return;
        }

        if(velocidade == 0){
            System.out.println("O carro encontra-se parado");
            return;
        }

        int minimo = 0;

        if(marcha > 1){
            minimo = (marcha - 1) * 20;
        }

        if(velocidade > minimo){
            velocidade--;
            System.out.println("Velocidade atual: " + velocidade + " km/h");
        }else{
            System.out.println("Reduza a marcha");
        }
    }

    public void direcaoCarro(String direcao){
        if(!ligado){
            System.out.println("Carro encontr-se desligado");
            return;
        }
        if(velocidade < 1 || velocidade <40){
            System.out.println("Só é permitido virar com velocidade entre 1 e 40 km/h");
            return;
        }

        if(direcao.equalsIgnoreCase("esquerda") || direcao.equalsIgnoreCase("direita")){
            System.out.println("Virando para " + direcao);
        }else{
            System.out.println("Direção inválida");
        }

    }
}
