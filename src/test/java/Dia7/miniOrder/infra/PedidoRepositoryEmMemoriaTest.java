package Dia7.miniOrder.infra;

import org.junit.jupiter.api.Test;

// import Dia7.miniOrder.dominio.Pedido;
import Dia7.miniOrder.portas.PedidoRepository;

public class PedidoRepositoryEmMemoriaTest implements PedidoRepository{
    
    @Test
    void deveSalvarEPermitirBuscarPedido() {
        // buscarPorId(id);

    }
    
    
    // @Test
    // void deveRejeitarCategoriaVazia() {
    //     assertThrows(IllegalArgumentException.class,
    //         () -> new Venda("", new BigDecimal("100.00"))
    //     );
    // }

    // @Test
    // void deveCriarCategoriaValorValido() {
    //     Venda vendaTest = new Venda("Eletronico", new BigDecimal("100.00"));
    //     assertEquals("Eletronico", vendaTest.categoria());
    //     assertEquals(0, new BigDecimal("100.00").compareTo(vendaTest.total()));
    // }
    

    // @Override
    // public Pedido salvar(Pedido pedido){
    //     pedidos.put(pedido.id(), pedido);
    //     return pedido;
    // }
    // @Override
    // public Pedido buscarPorId(UUID id){
    //     return pedidos.get(id);
    // }
}