package conta;

public class ContaBanco {

    public int numeroConta;
    public String nome;
    public double depositoInicial;
    public final double taxa = 5.00;


    public ContaBanco(int numeroConta, String nome) {
        this.numeroConta = numeroConta;
        this.nome = nome;
    }


    public ContaBanco(int numeroConta, String nome, double depositoInicial) {
        this.numeroConta = numeroConta;
        this.nome = nome;
        deposito(depositoInicial);
    }


    public double deposito(double valorDeposito){
        return depositoInicial += valorDeposito ;
    }

    public double saque(double valorSaque){
        return  depositoInicial -= (valorSaque + taxa);
    }

    @Override
    public String toString() {
        return "Conta do Banco " +
                "Número da Conta " + numeroConta +
                ", Nome " + nome +
                ", Deposito inicial " + depositoInicial +
                ' ';
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getDepositoInicial() {
        return depositoInicial;
    }


}
