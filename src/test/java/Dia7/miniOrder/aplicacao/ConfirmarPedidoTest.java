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
        Produto produto = new Produto("supunhetamos", "cabo de assoura", new BigDecimal("10.0"), 1);
        Item item = new Item(produto, 1);
        pedido.adicionarItem(item);
        
        PedidoRepositoryEmMemoria pedidoRepositoryEmMemoria = new PedidoRepositoryEmMemoria();
        
        ConfirmarPedido confirmarPedido = new ConfirmarPedido(pedidoRepositoryEmMemoria);
        Pedido confirmar = confirmarPedido.executar(pedido);
        
        assertEquals(EstadoPedido.CONFIRMADO, pedido.estado());
        
        assertSame(pedido, confirmar);
        assertSame(pedido, pedidoRepositoryEmMemoria.buscarPorId(pedido.id()));
    }
    
    @Test
    void DeveRejeitarConfirmacaoDeUmPedidoVazioEnaoSalvar(){

        Pedido pedido = new Pedido();
        PedidoRepositoryEmMemoria pedidoRepositoryEmMemoria = new PedidoRepositoryEmMemoria();
        ConfirmarPedido confirmarPedido = new ConfirmarPedido(pedidoRepositoryEmMemoria);

        assertThrows(IllegalArgumentException.class, () -> confirmarPedido.executar(pedido));
        
        assertNull(pedidoRepositoryEmMemoria.buscarPorId(pedido.id()));
    }
}
