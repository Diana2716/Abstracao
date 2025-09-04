abstract class Conta {
    protected int numero;
    protected String agencia;
    protected String titular;
    protected double saldo;

    public Conta(int numero, String agencia, String titular, double saldoInicial) {
        this.numero = numero;
        this.agencia = agencia;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso.");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso.");
        } else {
            System.out.println("Saldo insuficiente ou valor inválido.");
        }
    }

    public void exibirSaldo() {
        System.out.println("Saldo atual: R$ " + saldo);
    }

    public abstract double calcularTarifaMensal();

    public boolean login(String titular, int numero, String agencia) {
        return this.titular.equalsIgnoreCase(titular) && this.numero == numero && this.agencia.equals(agencia);
    }
}
