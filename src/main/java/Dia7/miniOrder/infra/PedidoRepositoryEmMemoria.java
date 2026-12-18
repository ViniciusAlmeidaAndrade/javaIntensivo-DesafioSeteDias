package Dia7.miniOrder.infra;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import Dia7.miniOrder.dominio.Pedido;
import Dia7.miniOrder.portas.PedidoRepository;

public class PedidoRepositoryEmMemoria implements PedidoRepository{
    
    private final Map<UUID, Pedido> pedidos = new HashMap<>();

    @Override
    public Pedido salvar(Pedido pedido){
        pedidos.put(pedido.id(), pedido);
        return pedido;
    }
    @Override
    public Pedido buscarPorId(UUID id){
        return pedidos.get(id);
    }
}