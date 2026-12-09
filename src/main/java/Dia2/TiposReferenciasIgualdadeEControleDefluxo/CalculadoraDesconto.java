package Dia2.TiposReferenciasIgualdadeEControleDefluxo;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculadoraDesconto {
    private final BigDecimal precoProduto;

    public CalculadoraDesconto(BigDecimal precoProduto){
        validadorCalculadoraDesconto(precoProduto);
        this.precoProduto = precoProduto;
    }
    
    private static void validadorCalculadoraDesconto(BigDecimal precoProduto){
        if ( precoProduto == null || precoProduto.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O Produto deve receber um valor valido");
        }
    }
    
    public BigDecimal calcularDesconto(TipoCliente tipoCliente){    
        BigDecimal centena = new BigDecimal("100");
        BigDecimal desconto = precoProduto.multiply(tipoCliente.getDesconto()).divide(centena, 10, RoundingMode.HALF_EVEN);
        BigDecimal precoFinal; 
        
        precoFinal = precoProduto.subtract(desconto).setScale(2, RoundingMode.HALF_EVEN);
        return precoFinal;
    }

}
