package Dia1.OrientaçãoaObjetosDesdeOPrimeiroPrograma;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

class ContaBancariaTest{
    @Test 
    void deveCriarContaComSaldoPositivo(){
        ContaBancaria contaBancaria = new ContaBancaria(new BigDecimal("100.00"));
        assertEquals(0, new BigDecimal("100.00").compareTo(contaBancaria.getSaldo()));
    }
    
    @Test 
    void deveRejeitarSaldoInicialNegativo(){
        assertThrows(IllegalArgumentException.class, () -> {
            new ContaBancaria(new BigDecimal("-100.00"));
        });
    }
    
    @Test 
    void deveRejeitarSaldoInicialNulo(){
        assertThrows(IllegalArgumentException.class, () ->{
            new ContaBancaria(null);
        });
    }

    @Test 
    void deveAceitarSaldoInicialIgualZero(){
        ContaBancaria contaBancaria = new ContaBancaria(BigDecimal.ZERO);
        assertEquals(0, new BigDecimal("0.0").compareTo(contaBancaria.getSaldo()));
    }
}
