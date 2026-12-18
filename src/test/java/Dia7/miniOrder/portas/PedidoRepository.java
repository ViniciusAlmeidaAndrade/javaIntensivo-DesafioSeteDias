package Dia7.miniOrder.portas;

import java.util.UUID;

import Dia7.miniOrder.dominio.Pedido;

public interface PedidoRepository {
    Pedido salvar(Pedido pedido);
    Pedido buscarPorId(UUID id);
}