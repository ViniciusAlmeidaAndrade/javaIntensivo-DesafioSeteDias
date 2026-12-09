package Dia2.TiposReferenciasIgualdadeEControleDefluxo;

import java.math.BigDecimal;

public class MainDia {
    public static void main(String[] args) {

        // BigDecimal desconto = TipoCliente.MEIA.getDesconto();
        BigDecimal valor = new BigDecimal("100");
        CalculadoraDesconto calculadoraDesconto = new CalculadoraDesconto(valor);

        System.out.println("Preço do produto com desconto: " + calculadoraDesconto.calcularDesconto(TipoCliente.MEIA));
    }
}
