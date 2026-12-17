import java.math.BigDecimal;
import java.math.RoundingMode;

public class contaBancaria {
    // Conta associada a este objeto ContaBancaria.
    private final Conta conta;
    // Limite total do cheque especial desta conta.
    private final BigDecimal limiteChequeEspecial;
    // Taxas de uso do cheque especial que ainda não foram cobradas.
    private BigDecimal taxaPendente;

    // Constantes monetárias. BigDecimal é usado para evitar
    // imprecisões comuns em cálculos com números decimais.
    private static final BigDecimal ZERO =  new BigDecimal("0.00");
    private static final BigDecimal LIMITE_BASE = new BigDecimal("500.00");
    private static final BigDecimal CHEQUE_MINIMO = new BigDecimal("50.00");
    // O limite será 50% do depósito inicial quando ele passar
    // do valor definido em LIMITE_BASE.
    private static final BigDecimal PERCENTUAL_LIMITE = new BigDecimal("0.50");
    // Taxa de 20% sobre o valor novo utilizado do cheque especial.
    private static final BigDecimal TAXA_CHEQUE = new BigDecimal("0.20");

    // Cria o objeto bancário e define o limite do cheque especial.
    public contaBancaria(Conta conta){

        if (conta == null){
            throw new IllegalArgumentException("Conta inválida.");
        }
        this.conta = conta;
        this.taxaPendente = ZERO;
        // No início, não há taxas aguardando cobrança.
        BigDecimal deposito = conta.getDepositoInicial();
        // Se o depósito for de até R$ 500, o limite é R$ 50.
        if(deposito.compareTo(LIMITE_BASE) <= 0) {
            this.limiteChequeEspecial = CHEQUE_MINIMO;
        }else{
            // Se passar de R$ 500, o limite é metade do depósito.
            this.limiteChequeEspecial = deposito.multiply(PERCENTUAL_LIMITE);
        }
    }
        // Exibe o saldo da conta e o total disponível,
        // que inclui o limite do cheque especial.
        public void consultaSaldo(){
          System.out.println("\n==== SALDO ====");

          System.out.println("Titular: " + conta.getTitular());
            // Pode ser negativo caso a conta esteja usando o cheque especial.
          System.out.println("Saldo da Conta: R$ " + conta.getSaldo());

          System.out.println("Total disposnível: R$ " + getSaldoDisponivel());
        }
    // Exibe informações sobre o limite e eventuais taxas pendentes.
        public void consultaChequeEspecial(){
            System.out.println("\n==== CHEQUE ESPECIAL ====");

            System.out.println("Limite Total: R$: " + limiteChequeEspecial);

            System.out.println("Limite utilizado: R$ " + conta.getSaldo());

            System.out.println("Limite disposnível: R$ " + getChequeEspecialDisponivel());

            System.out.println("Taxa pendente: R$ " + taxaPendente);
        }
        // Adiciona dinheiro ao saldo da conta.
        public void depositar(BigDecimal valor){

            if(!valorValido(valor)){
                System.out.println("Valor de depósito inválido");
                return;
            }
            // Soma o depósito ao saldo atual.
            conta.atualizaSaldo(conta.getSaldo().add(valor));

            System.out.println("Depósito realizado com sucesso!");
            // Depois do depósito, tenta cobrar as taxas pendentes.
            cobrarTaxaPendente();
        }
       // Tenta sacar dinheiro da conta.
        public void sacar(BigDecimal valor) {
            // O saque só é confirmado se o débito for válido
            // e houver saldo disponível, incluindo o cheque especial.
            if (realizarDebito(valor)) {
                System.out.println("Sauqe realizado com sucesso");
            }
        }
    // Tenta pagar um boleto usando o saldo e o limite disponíveis.
        public void pagarBoleto(BigDecimal valor){

                if(realizarDebito(valor)){
                    System.out.println("Boleto pago com Sucesso");
                }
        }
    // Informa se há uso do cheque especial e mostra o valor utilizado.
        public void verificaChequeEspecial(){

                if(getChequeEspecialUtilizado().compareTo(ZERO) > 0){
                    System.out.println("A conta está utilizando o cheque especial");

                    System.out.println("Valor utilizado R$: " + getChequeEspecialUtilizado());
                }else{

                    System.out.println("A conta não está utilizando o cheque especial.");
                }
            // Mostra a taxa somente quando há algum valor pendente.
                if(taxaPendente.compareTo(ZERO) > 0){
                    System.out.println("Taxa pendente: R$ " + taxaPendente);
                }

        }
        // Calcula quanto do cheque especial está sendo usado.
        // Se o saldo for negativo, o valor utilizado é o seu módulo
        private BigDecimal getChequeEspecialUtilizado(){
            if(conta.getSaldo().compareTo(ZERO) < 0){
                return conta.getSaldo().negate();
            }

            return ZERO;
        }
    // Calcula quanto ainda pode ser usado do cheque especial.
        private BigDecimal getChequeEspecialDisponivel(){
            return limiteChequeEspecial.subtract(getChequeEspecialUtilizado());
        }
    // Calcula o total disponível para gastar:
    // saldo atual mais o limite total do cheque especial.
        private BigDecimal getSaldoDisponivel(){
            return conta.getSaldo().add(limiteChequeEspecial);
        }
    // Valida um valor monetário.
        private boolean valorValido(BigDecimal valor){

            return valor != null && valor.scale() <= 2 && valor.compareTo(ZERO) > 0;

        }
    // Executa um débito, usado tanto para saques quanto para boletos.
        private boolean realizarDebito(BigDecimal valor){
           if (!valorValido(valor)){
               System.out.println("Valor inválido");
               return false;
           }
            // Impede que a operação ultrapasse saldo + limite.
           if(valor.compareTo(getSaldoDisponivel()) > 0){
               System.out.println("Saldo insuficiente");
               return false;
           }
            // Guarda quanto do limite estava sendo usado antes do débito.
           BigDecimal utilizadoAntes = getChequeEspecialUtilizado();
            // Subtrai o valor solicitado do saldo.
           BigDecimal novoSaldo = conta.getSaldo().subtract(valor);

           conta.atualizaSaldo(novoSaldo);
            // Verifica quanto do limite está sendo usado depois do débito.
           BigDecimal utilizadoDepois = getChequeEspecialUtilizado();
            // A diferença representa o valor novo utilizado nesta operação.
           BigDecimal novoUso = utilizadoDepois.subtract(utilizadoAntes);
            // A taxa é calculada somente sobre o aumento do uso do limite.
           if (novoUso.compareTo(ZERO) > 0){
               // Arredonda a taxa para duas casas decimais.
               BigDecimal taxa = novoUso.multiply((TAXA_CHEQUE).setScale(2,RoundingMode.HALF_UP));
               // Soma a nova taxa às taxas que ainda não foram cobradas.
               taxaPendente = taxaPendente.add(taxa);

               System.out.println("Cheque Especial utilizado: R$" + novoUso);
           }

           return true;
        }
    // Tenta descontar do saldo as taxas acumuladas.
        private void cobrarTaxaPendente(){
            if (taxaPendente.compareTo(ZERO) <= 0) {
                return;
            }
            // Só cobra se o saldo atual cobrir a taxa inteira.
            if(conta.getSaldo().compareTo(taxaPendente) >= 0){
                conta.atualizaSaldo(conta.getSaldo().subtract(taxaPendente));

                System.out.println("Taxa do Cheque especial cobrada: R$ " + taxaPendente);
                // Zera o valor pendente depois da cobrança.
                taxaPendente = ZERO;
            }else{

                System.out.println("Existe uma taxa pendente de R$ " + taxaPendente);
            }
        }


}
