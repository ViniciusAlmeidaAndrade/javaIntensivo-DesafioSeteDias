package Dia2.TiposReferenciasIgualdadeEControleDefluxo;

import java.math.BigDecimal;

public enum TipoCliente {

    COMUM(BigDecimal.valueOf(0)),
    MEIA(BigDecimal.valueOf(50)),
    SOCIO(BigDecimal.valueOf(55)),
    SOCIOVIP(BigDecimal.valueOf(60));

    private final BigDecimal desconto;
    
    TipoCliente(BigDecimal desconto){
        this.desconto = desconto;
    }

    public BigDecimal getDesconto(){
        return desconto;
    }
}
