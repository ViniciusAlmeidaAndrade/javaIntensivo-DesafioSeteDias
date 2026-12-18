package Dia7.miniOrder.dominio;

import java.math.BigDecimal;

public class Item {
    private final Produto produto;
    private final int quantidade;

    public Item(Produto produto, int quantidade){
        validadorItem(produto, quantidade);
        this.produto = produto;
        this.quantidade = quantidade;
    }
    
    private static void validadorItem(Produto produto, int quantidade){
        if (produto == null) {
            throw new IllegalArgumentException("Estrutura de produto não poe ser nulo");
        }

        if (quantidade <= 0) {
            throw new IllegalArgumentException("Item deve ter uma quantidade maior que zero");
        }
    }

    public Produto produto(){
        return produto;
    }
    public int quantidade(){
        return quantidade;
    }

    public BigDecimal subtotal(){
        return produto.preco().multiply(BigDecimal.valueOf(this.quantidade));
    }
}
