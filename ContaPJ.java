class ContaPJ extends Conta {
    private final double tarifaMensal = 20.0;
    private final double taxaSaque = 1.5;

    public ContaPJ(int numero, String agencia, String titular, double saldoInicial) {
        super(numero, agencia, titular, saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        double valorTotal = valor + taxaSaque;
        if (valor > 0 && saldo >= valorTotal) {
            saldo -= valorTotal;
            System.out.println("Saque de R$ " + valor + " realizado com taxa de R$ " + taxaSaque);
        } else {
            System.out.println("Saldo insuficiente ou valor inválido.");
        }
    }

    @Override
    public double calcularTarifaMensal() {
        return tarifaMensal;
    }
}
