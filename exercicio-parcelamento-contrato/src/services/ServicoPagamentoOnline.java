 package services;

public interface ServicoPagamentoOnline {

    double taxaPagamento(double quantia);
    double taxaJuros(double quantia, int meses);

}
