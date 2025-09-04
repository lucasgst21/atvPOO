public class ContaBancaria {

    public String numeroConta;
    private double saldo;

    public ContaBancaria(){
        this.numeroConta = "16781";
        this.saldo = 123.59;
    }

    public ContaBancaria(String numeroConta, double saldo) {
        this.numeroConta = numeroConta;
        this.saldo = saldo;
    }

    public void exibirSaldo(){
        System.out.println("Saldo: " + saldo);
    }
}
