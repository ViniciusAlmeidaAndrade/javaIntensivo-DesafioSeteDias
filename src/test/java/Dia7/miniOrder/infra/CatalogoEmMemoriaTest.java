package Dia7.miniOrder.infra;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import Dia7.miniOrder.dominio.Produto;

public class CatalogoEmMemoriaTest {
    
    @Test
    void deveCadastrarEBuscarProduto(){
        Produto produto = new Produto("0001", "mouse", new BigDecimal("100.00"), 1);
        CatalogoEmMemoria catalogoEmMemoria = new CatalogoEmMemoria();
    
        String produtoSku = produto.sku();
        catalogoEmMemoria.cadastrar(produto);

        assertEquals(Optional.of(produto), catalogoEmMemoria.buscarProdutoSku(produtoSku));
    }
    
    @Test
    void develistarProduto(){
        Produto produto = new Produto("0001", "mouse", new BigDecimal("100.00"), 1);
        
        CatalogoEmMemoria catalogoEmMemoria = new CatalogoEmMemoria();
        
        catalogoEmMemoria.cadastrar(produto);
        
        assertEquals(List.of(produto), catalogoEmMemoria.listar());
    }
    
    @Test
    void deveRetornarNuloQuandoProdutoNaoExistir(){
        CatalogoEmMemoria catalogoEmMemoria = new CatalogoEmMemoria();
        
        assertTrue(catalogoEmMemoria.buscarProdutoSku("9999").isEmpty());
    }
    
    @Test
    void deveRejeitarCadastroDeSkuDuplicado(){
        CatalogoEmMemoria catalogoEmMemoria = new CatalogoEmMemoria();
        Produto produto1 = new Produto("0001", "teclado", new BigDecimal("150.00"), 2);
        catalogoEmMemoria.cadastrar(produto1);

        Produto produto2 = new Produto("0001", "mouse", new BigDecimal("100.00"), 1);
        
        assertThrows(IllegalArgumentException.class, 
            ()-> catalogoEmMemoria.cadastrar(produto2));
        
        assertEquals(Optional.of(produto1), catalogoEmMemoria.buscarProdutoSku("0001"));
    
        Optional<Produto> produtoEncontrado = catalogoEmMemoria.buscarProdutoSku("0001");
        
        assertEquals(produto1, produtoEncontrado.orElseThrow());
        
        Produto produtoRecuperado = produtoEncontrado.orElseThrow();

        int estoque = produtoRecuperado.estoque();

        assertEquals(2, estoque);
    }
}
