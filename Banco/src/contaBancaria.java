import java.math.BigDecimal;
import java.math.RoundingMode;

public class contaBancaria {
    private final Conta conta;
    private final BigDecimal limiteChequeEspecial;
    private BigDecimal taxaPendente;

    private static final BigDecimal ZERO =  new BigDecimal("0.00");
    private static final BigDecimal LIMITE_BASE = new BigDecimal("500.00");
    private static final BigDecimal CHEQUE_MINIMO = new BigDecimal("50.00");
    private static final BigDecimal PERCENTUAL_LIMITE = new BigDecimal("0.50");
    private static final BigDecimal TAXA_CHEQUE = new BigDecimal("0.20");

    public contaBancaria(Conta conta){

        if (conta == null){
            throw new IllegalArgumentException("Conta inválida.");
        }
        this.conta = conta;
        this.taxaPendente = ZERO;

        BigDecimal deposito = conta.getDepositoInicial();

        if(deposito.compareTo(LIMITE_BASE) <= 0) {
            this.limiteChequeEspecial = CHEQUE_MINIMO;
        }else{
            this.limiteChequeEspecial = deposito.multiply(PERCENTUAL_LIMITE);
        }
    }

        public void consultaSaldo(){
          System.out.println("\n==== SALDO ====");

          System.out.println("Titular: " + conta.getTitular());

          System.out.println("Saldo da Conta: R$ " + conta.getSaldo());

          System.out.println("Total disposnível: R$ " + getSaldoDisponivel());
        }

        public void consultaChequeEspecial(){
            System.out.println("\n==== CHEQUE ESPECIAL ====");

            System.out.println("Limite Total: R$: " + limiteChequeEspecial);

            System.out.println("Limite utilizado: R$ " + conta.getSaldo());

            System.out.println("Limite disposnível: R$ " + getChequeEspecialDisponivel());

            System.out.println("Taxa pendente: R$ " + taxaPendente);
        }

        public void depositar(BigDecimal valor){

            if(!valorValido(valor)){
                System.out.println("Valor de depósito inválido");
                return;
            }

            conta.atualizaSaldo(conta.getSaldo().add(valor));

            System.out.println("Depósito realizado com sucesso!");

            cobrarTaxaPendente();
        }

        public void sacar(BigDecimal valor) {

            if (realizarDebito(valor)) {
                System.out.println("Sauqe realizado com sucesso");
            }
        }
        public void pagarBoleto(BigDecimal valor){

                if(realizarDebito(valor)){
                    System.out.println("Boleto pago com Sucesso");
                }
        }

        public void verificaChequeEspecial(){

                if(getChequeEspecialUtilizado().compareTo(ZERO) > 0){
                    System.out.println("A conta está utilizando o cheque especial");

                    System.out.println("Valor utilizado R$: " + getChequeEspecialUtilizado());
                }else{

                    System.out.println("A conta não está utilizando o cheque especial.");
                }

                if(taxaPendente.compareTo(ZERO) > 0){
                    System.out.println("Taxa pendente: R$ " + taxaPendente);
                }

        }

        private BigDecimal getChequeEspecialUtilizado(){
            if(conta.getSaldo().compareTo(ZERO) < 0){
                return conta.getSaldo().negate();
            }

            return ZERO;
        }

        private BigDecimal getChequeEspecialDisponivel(){
            return limiteChequeEspecial.subtract(getChequeEspecialUtilizado());
        }

        private BigDecimal getSaldoDisponivel(){
            return conta.getSaldo().add(limiteChequeEspecial);
        }

        private boolean valorValido(BigDecimal valor){

            return valor != null && valor.scale() <= 2 && valor.compareTo(ZERO) > 0;

        }

        private boolean realizarDebito(BigDecimal valor){
           if (!valorValido(valor)){
               System.out.println("Valor inválido");
               return false;
           }

           if(valor.compareTo(getSaldoDisponivel()) > 0){
               System.out.println("Saldo insuficiente");
               return false;
           }

           BigDecimal utilizadoAntes = getChequeEspecialUtilizado();

           BigDecimal novoSaldo = conta.getSaldo().subtract(valor);

           conta.atualizaSaldo(novoSaldo);

           BigDecimal utilizadoDepois = getChequeEspecialUtilizado();

           BigDecimal novoUso = utilizadoDepois.subtract(utilizadoAntes);

           if (novoUso.compareTo(ZERO) > 0){
               BigDecimal taxa = novoUso.multiply((TAXA_CHEQUE).setScale(2,RoundingMode.HALF_UP));

               taxaPendente = taxaPendente.add(taxa);

               System.out.println("Cheque Especial utilizado: R$" + novoUso);
           }

           return true;
        }

        private void cobrarTaxaPendente(){
            if (taxaPendente.compareTo(ZERO) <= 0) {
                return;
            }

            if(conta.getSaldo().compareTo(taxaPendente) >= 0){
                conta.atualizaSaldo(conta.getSaldo().subtract(taxaPendente));

                System.out.println("Taxa do Cheque especial cobrada: R$ " + taxaPendente);

                taxaPendente = ZERO;
            }else{

                System.out.println("Existe uma taxa pendente de R$ " + taxaPendente);
            }
        }


}
