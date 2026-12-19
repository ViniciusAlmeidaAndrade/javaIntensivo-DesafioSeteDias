package Dia7.miniOrder.infra;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;

import Dia7.miniOrder.dominio.Pedido;


public class PedidoRepositoryEmMemoriaTest {
    
    @Test
    void deveSalvarEPermitirBuscarPedido() {
        Pedido pedido = new Pedido();
        UUID pedidoId = pedido.id();
        PedidoRepositoryEmMemoria pedidoRepositoryEmMemoria = new PedidoRepositoryEmMemoria();
        assertEquals(pedidoRepositoryEmMemoria.salvar(pedido), pedidoRepositoryEmMemoria.buscarPorId(pedidoId));
    }
    
    @Test
    void deveRetornarNuloQuandoPedidoNaoExistir(){
        PedidoRepositoryEmMemoria pedidoRepositoryEmMemoria = new PedidoRepositoryEmMemoria();
        Pedido pedido = new Pedido();
        UUID pedidoId = pedido.id();
        assertNull(pedidoRepositoryEmMemoria.buscarPorId(pedidoId));
    }
    
}