public class ContaCorrente {
    private Titular titular;
    private int numeroConta;
    private String agencia;
    private double saldo;

    public ContaCorrente(Titular titular, int numeroConta, String agencia, double saldoInicial) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.saldo = saldoInicial;
    }

    public boolean sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo = saldo - valor;
            return true;
        } else {
            return false;
        }
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo = saldo + valor;
        }
    }

    public boolean transferir(ContaCorrente contaDestino, double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo = saldo - valor;
            contaDestino.saldo = contaDestino.saldo + valor;
            return true;
        } else {
            return false;
        }
    }

    public void exibirExtrato() {
        System.out.println("\n--- Extrato da Conta ---");
        System.out.println("Numero da Conta: " + numeroConta);
        System.out.println("Nome do Titular: " + titular.getNome());
        System.out.println("Saldo: R$ " + saldo);
        System.out.println("------------------------\n");
    }

    public int getNumeroConta() {
        return numeroConta;
    }
}
