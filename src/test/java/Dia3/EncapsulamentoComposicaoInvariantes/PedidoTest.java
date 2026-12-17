package Dia3.EncapsulamentoComposicaoInvariantes;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PedidoTest {

    @Test
    void deveRejeitarAlteracao(){
        Pedido pedido = new Pedido();
        Item item = new Item("Item teste", 1);
        pedido.adicionar(item);
        assertThrows(UnsupportedOperationException.class,
           () -> pedido.itens().add(item)
        );
    }
}
