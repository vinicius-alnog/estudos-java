package services;

public class ServicoPaypal implements ServicoPagamentoOnline {

    @Override
    public double taxaPagamento(double quantia) {
        return quantia * 0.02;
    }

    @Override
    public double taxaJuros(double quantia, int meses) {
        return quantia * 0.01 * meses;
    }

}
