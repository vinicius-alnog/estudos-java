package services;

import java.time.LocalDate;
import entities.*;

public class ServicoContrato {

    private ServicoPagamentoOnline servicoPagamentoOnline;

    public ServicoContrato(ServicoPagamentoOnline servicoPagamentoOnline) {
        this.servicoPagamentoOnline = servicoPagamentoOnline;
    }

    public void processamentoContrato(Contrato contrato, int meses) {
        
        double parcelaBasica = contrato.getValorTotal() / meses;

        for (int i = 1; i <= meses; i++) {
            LocalDate vencimentoParcela = contrato.getData().plusMonths(i);

            double taxaJuros = servicoPagamentoOnline.taxaJuros(parcelaBasica, i);
            double taxaPagamento = servicoPagamentoOnline.taxaPagamento(parcelaBasica + taxaJuros);
            double parcela = parcelaBasica + taxaJuros + taxaPagamento;

            contrato.getParcelas().add(new Parcelas(vencimentoParcela, parcela));
        }
    }
    

}
