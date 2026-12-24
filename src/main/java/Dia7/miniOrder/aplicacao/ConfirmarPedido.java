package Dia7.miniOrder.aplicacao;

import java.util.HashMap;
import java.util.Map;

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
        Map<String, Integer> qtdPorSku = new HashMap<>();
        Map<String, Produto> produtos = new HashMap<>();
        
        for(Item item : pedido.itens()){
            String sku = item.produto().sku();
            int atual = qtdPorSku.getOrDefault(sku, 0);
            qtdPorSku.put(sku, atual + item.quantidade());
            produtos.put(sku, item.produto());
        }

        for(Map.Entry<String, Integer> entry : qtdPorSku.entrySet()){
            String sku = entry.getKey();
            int quantidadeTotal = entry.getValue();
            Produto produtoRetornado = produtos.get(sku);
            int estoqueDisponivel = produtoRetornado.estoque();
            
            if (quantidadeTotal > estoqueDisponivel){
                throw new IllegalArgumentException("Estoque insuficiente");
            }
        }

        pedido.confirmar();
        
        for(Map.Entry<String, Integer> entry : qtdPorSku.entrySet()){
            String sku = entry.getKey();
            Produto produtoRetornado = produtos.get(sku);
            int quantidadeTotal = entry.getValue();
            
            produtoRetornado.baixarEstoque(quantidadeTotal);
        }
        
        return pedidoRepository.salvar(pedido);
    }
}
