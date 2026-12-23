package Dia7.miniOrder.infra;

import Dia7.miniOrder.dominio.Produto;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProdutoTest {
    @Test
    void deveRejeitarQuantidadeMaiorQueEstoque(){
        Produto produto = new Produto("0001", "celular", new BigDecimal("2000.00"), 10);
        
        assertThrows(IllegalArgumentException.class, ()-> produto.baixarEstoque(11));

        assertEquals(10, produto.estoque());
    }

    @Test
    void deveDiminuirEstoqueSeQuantidadeForSuficiente(){
        Produto produto = new Produto("0001", "celular", new BigDecimal("2000.00"), 10);
        
        produto.baixarEstoque(7);
        
        assertEquals(3, produto.estoque());
    }
    @Test
    void deveRejeitarBaixaComQuantidadeZero(){
        Produto produto = new Produto("0001", "celular", new BigDecimal("2000.00"), 10);
        
        assertThrows(IllegalArgumentException.class, ()-> produto.baixarEstoque(0));
        
        assertEquals(10, produto.estoque());
    }
    @Test
    void deveRejeitarBaixaComQuantidadeNegativa(){
        Produto produto = new Produto("0001", "celular", new BigDecimal("2000.00"), 10);
        
        assertThrows(IllegalArgumentException.class, ()-> produto.baixarEstoque(-1));

        assertEquals(10, produto.estoque());
    }

}