package Dia7.miniOrder.aplicacao;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import Dia7.miniOrder.dominio.EstadoPedido;
import Dia7.miniOrder.dominio.Item;
import Dia7.miniOrder.dominio.Pedido;
import Dia7.miniOrder.dominio.Produto;
import Dia7.miniOrder.infra.PedidoRepositoryEmMemoria;

public class ConfirmarPedidoTest {

    @Test
    void deveConfirmarESalvarUmPedidoValido(){
        Pedido pedido = new Pedido();
        Produto produto = new Produto("0001", "cabo de vassoura", new BigDecimal("10.0"), 1);
        Item item = new Item(produto, 1);
        pedido.adicionarItem(item);
        
        PedidoRepositoryEmMemoria pedidoRepositoryEmMemoria = new PedidoRepositoryEmMemoria();
        
        ConfirmarPedido confirmarPedido = new ConfirmarPedido(pedidoRepositoryEmMemoria);
        Pedido confirmar = confirmarPedido.executar(pedido);
        
        assertEquals(EstadoPedido.CONFIRMADO, pedido.estado());
        
        assertSame(pedido, confirmar);
        assertSame(pedido, pedidoRepositoryEmMemoria.buscarPorId(pedido.id()));

        assertEquals(0, produto.estoque());
    }
    @Test
    void deveConfirmarESalvarComDoisProdutos(){
        Pedido pedido = new Pedido();
        Produto produtoA = new Produto("0001", "cabo de vassoura", new BigDecimal("10.0"), 5);
        Produto produtoB = new Produto("0002", "vassoura", new BigDecimal("10.0"), 2);
        Item itemA = new Item(produtoA, 3);
        Item itemB = new Item(produtoB, 2);
        pedido.adicionarItem(itemA);
        pedido.adicionarItem(itemB);
        
        PedidoRepositoryEmMemoria pedidoRepositoryEmMemoria = new PedidoRepositoryEmMemoria();
        
        ConfirmarPedido confirmarPedido = new ConfirmarPedido(pedidoRepositoryEmMemoria);
        Pedido confirmar = confirmarPedido.executar(pedido);
        
        assertEquals(EstadoPedido.CONFIRMADO, pedido.estado());
        
        assertSame(pedido, confirmar);
        assertSame(pedido, pedidoRepositoryEmMemoria.buscarPorId(pedido.id()));

        assertEquals(2, produtoA.estoque());
        assertEquals(0, produtoB.estoque());
    }
    
    @Test
    void deveRejeitarConfirmacaoDeUmPedidoVazioEnaoSalvar(){
        
        Pedido pedido = new Pedido();
        PedidoRepositoryEmMemoria pedidoRepositoryEmMemoria = new PedidoRepositoryEmMemoria();
        ConfirmarPedido confirmarPedido = new ConfirmarPedido(pedidoRepositoryEmMemoria);

        assertThrows(IllegalArgumentException.class, () -> confirmarPedido.executar(pedido));
        
        assertNull(pedidoRepositoryEmMemoria.buscarPorId(pedido.id()));
    }

    @Test
    void deveRejeitarPedidoSemEstoqueSuficiente(){

        Pedido pedido = new Pedido();
        Produto produtoA = new Produto("0001", "Ventilador", new BigDecimal("200.00"), 5);
        Produto produtoB = new Produto("0002", "Ventilador", new BigDecimal("200.00"), 2);

        Item itemA = new Item(produtoA, 3);
        Item itemB = new Item(produtoB, 3);

        pedido.adicionarItem(itemA);
        pedido.adicionarItem(itemB);
        
        PedidoRepositoryEmMemoria pedidoRepositoryEmMemoria = new PedidoRepositoryEmMemoria();
        
        ConfirmarPedido confirmarPedido = new ConfirmarPedido(pedidoRepositoryEmMemoria);
        
        
        assertThrows(IllegalArgumentException.class, () -> confirmarPedido.executar(pedido));
        
        assertEquals(EstadoPedido.ABERTO, pedido.estado());
        assertEquals(5, produtoA.estoque());
        assertEquals(2, produtoB.estoque());
        assertNull(pedidoRepositoryEmMemoria.buscarPorId(pedido.id()));
    }
    
    @Test
    void deveRejeitarSkuDuplicado(){
        Pedido pedido = new Pedido();
        Produto produto = new Produto("0001", "Ventilador", new BigDecimal("200.00"), 5);
        
        Item itemA = new Item(produto, 3);
        Item itemB = new Item(produto, 3);
        
        pedido.adicionarItem(itemA);
        pedido.adicionarItem(itemB);
        
        PedidoRepositoryEmMemoria pedidoRepositoryEmMemoria = new PedidoRepositoryEmMemoria();
        
        ConfirmarPedido confirmarPedido = new ConfirmarPedido(pedidoRepositoryEmMemoria);
        
        assertThrows(IllegalArgumentException.class, () -> confirmarPedido.executar(pedido));
        
        assertNull(pedidoRepositoryEmMemoria.buscarPorId(pedido.id()));
        assertEquals(EstadoPedido.ABERTO, pedido.estado());
        assertEquals(5, produto.estoque());
    }
}
