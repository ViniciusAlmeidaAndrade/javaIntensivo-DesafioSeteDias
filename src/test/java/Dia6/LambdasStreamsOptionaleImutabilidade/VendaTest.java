package Dia6.LambdasStreamsOptionaleImutabilidade;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;


public class VendaTest {
 
    @Test
    
    void deveRejeitarCategoriaVazia() {
        assertThrows(IllegalArgumentException.class,
            () -> new Venda("", new BigDecimal("100.00"))
        );
    }

    @Test
    void deveCriarCategoriaValorValido() {
        Venda vendaTest = new Venda("Eletronico", new BigDecimal("100.00"));
        assertEquals("Eletronico", vendaTest.categoria());
        assertEquals(0, new BigDecimal("100.00").compareTo(vendaTest.total()));
    }

    @Test
    void deveRejeitarValorNegativo() {
        assertThrows(IllegalArgumentException.class,
            () -> new Venda("Eletronico", new BigDecimal("-100.00"))
        );
    }

    @Test
    void deveAceitarValorZero(){
        Venda vendaTest = new Venda("Alimenticios", BigDecimal.ZERO);
        assertEquals(0, BigDecimal.ZERO.compareTo(vendaTest.total()));
    }

    @Test
    void deveRejeitarTotalNulo(){
        assertThrows(IllegalArgumentException.class,
            () -> new Venda("Alimenticios", null)
        );
    }
}

   