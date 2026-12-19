package Dia7.miniOrder.aplicacao;

import Dia7.miniOrder.dominio.Pedido;
import Dia7.miniOrder.portas.PedidoRepository;

public class ConfirmarPedido {
    private final PedidoRepository pedidoRepository;

    public ConfirmarPedido(PedidoRepository pedidoRepository){
        this.pedidoRepository = pedidoRepository;
    }
    
    public Pedido executar(Pedido pedido){
        pedido.confirmar();

        return pedidoRepository.salvar(pedido);
    }
}
