package Dia4.RecordsEnumsSealedTypesePatternMatching;

import java.math.BigDecimal;

public enum Pagamento {
    APROVADO,
    NEGADO,
    PENDENTE;

    static Pagamento avaliar(BigDecimal preco, BigDecimal valorPago){
        if (valorPago == null) {
            return Pagamento.PENDENTE;
        } else if (valorPago.compareTo(preco) < 0) {
            return Pagamento.NEGADO;
        } else {
            return Pagamento.APROVADO;
        }
    }
}
