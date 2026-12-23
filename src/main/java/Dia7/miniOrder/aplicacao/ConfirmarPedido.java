package Dia7.miniOrder.aplicacao;

import Dia7.miniOrder.dominio.Item;
import Dia7.miniOrder.dominio.Pedido;
import Dia7.miniOrder.dominio.Produto;
import Dia7.miniOrder.portas.PedidoRepository;

public class ConfirmarPedido {
    private final PedidoRepository pedidoRepository;
    
    public ConfirmarPedido(PedidoRepository pedidoRepository){
        this.pedidoRepository = pedidoRepository;
    }
    
    public Pedido executar(Pedido pedido){
        for(Item item : pedido.itens()){
            Produto produto = item.produto();
            int quantidade = item.quantidade();
            
            if (produto.estoque() < quantidade) {
                throw new IllegalArgumentException("Estoque insuficiente");
            }
        }
        
        for(Item item : pedido.itens()){
            Produto produto = item.produto();
            int quantidade = item.quantidade();

            produto.baixarEstoque(quantidade);            
        }
        
        pedido.confirmar();

        return pedidoRepository.salvar(pedido);
    }
}
