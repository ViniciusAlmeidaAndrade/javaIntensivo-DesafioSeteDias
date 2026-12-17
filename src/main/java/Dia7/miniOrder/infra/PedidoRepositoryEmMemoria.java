package Dia7.miniOrder.infra;

import Dia7.miniOrder.portas.PedidoRepository;
import Dia7.miniOrder.dominio;
import java.util.Map;
import java.util.UUID;
import java.util.HashMap;

public class PedidoRepositoryEmMemoria implements PedidoRepository{
    
    private final Map<UUID, Pedido> pedidos = new HashMap<>();

    @Override
    public Pedido salvar(Pedido pedido){
        pedidos.put(pedido.UUID, pedido);
        return pedido;
    }
}