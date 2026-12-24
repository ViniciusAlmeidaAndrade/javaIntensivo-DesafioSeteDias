package Dia7.miniOrder.dominio;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Pedido {
    private final UUID id;
    private final List<Item> itens;
    private EstadoPedido estado;
    
    public Pedido(){
        this.id = UUID.randomUUID();
        this.itens = new ArrayList<>();
        this.estado = EstadoPedido.ABERTO;
    }

    public UUID id(){
        return id;
    }

    public List<Item> itens(){
        return List.copyOf(itens);
    }

    public EstadoPedido estado(){
        return estado;
    }

    public void adicionarItem(Item item){
        if (item == null) {
            throw new IllegalArgumentException("Acrescente um item para adicionar ao pedido");
        }
        if (estado != EstadoPedido.ABERTO) {
            throw new IllegalArgumentException("Não pode adicionar item se o pedido não está aberto");
        }
        itens.add(item);
    }

    public BigDecimal total(){
        BigDecimal total = BigDecimal.ZERO;
        
        for (Item item : itens) {
            total = total.add(item.subtotal());
        }

        return total;
    }

    public void confirmar(){
        if(itens.isEmpty()){
            throw new IllegalArgumentException("Não pode confirmar um pedido sem itens");
        }
        
        if (estado != EstadoPedido.ABERTO) {
            throw new IllegalArgumentException("Não pode confirmar um pedido confirmado ou cancelado");
        }
        
        estado = EstadoPedido.CONFIRMADO;
    }

    public void cancelar(){        
        if (estado != EstadoPedido.ABERTO) {
            throw new IllegalArgumentException("O pedido só pode ser cancelado enquanto estiver ABERTO");
        }

        estado = EstadoPedido.CANCELADO;
    }
}
