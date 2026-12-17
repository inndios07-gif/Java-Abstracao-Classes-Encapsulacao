import java.math.BigDecimal;
import java.math.RoundingMode;

public class Conta {

    // Atributos da conta
    private final String titular;

    private final int nConta;

    private BigDecimal saldo;

    private final BigDecimal depositoInicial;

    // Construtor
    public Conta(String titular, int nConta, BigDecimal depositoInicial){

        if(titular == null || titular.trim().isEmpty()){
            throw new IllegalArgumentException("Titular inválido.");
        }

        if(nConta <=0){
            throw new IllegalArgumentException("Número da conta invalido.");
        }

        if (depositoInicial == null || depositoInicial.compareTo(BigDecimal.ZERO) < 0){
            throw  new IllegalArgumentException("Depósito inicial inválido");
        }

        this.titular = titular.trim();
        this.nConta = nConta;

        this.depositoInicial = depositoInicial.setScale(2, RoundingMode.UNNECESSARY);
        this.saldo = this.depositoInicial;
    }

    public String getTitular() {
        return titular;
    }

    public int getnConta() {
        return nConta;
    }

    public  BigDecimal getSaldo() {
        return saldo;
    }

    public BigDecimal getDepositoInicial() {
        return depositoInicial;
    }

    void atualizaSaldo(BigDecimal novoSaldo){

        if(novoSaldo == null){
            throw new IllegalArgumentException("Saldo inválido");
        }
        this.saldo = novoSaldo.setScale(2, RoundingMode.UNNECESSARY);
    }

}
