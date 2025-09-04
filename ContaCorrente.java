class ContaCorrente extends Conta {
    private final double tarifa = 12.0;

    public ContaCorrente(int numero, String agencia, String titular, double saldoInicial) {
        super(numero, agencia, titular, saldoInicial);
    }

    @Override
    public double calcularTarifaMensal() {
        return tarifa;
    }
}