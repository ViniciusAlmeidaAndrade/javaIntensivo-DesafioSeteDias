package Dia7.miniOrder.dominio;

import java.math.BigDecimal;

public class Produto {
private final String sku;
private final String nome;
private final BigDecimal preco;
private int estoque;

public Produto(String sku, String nome, BigDecimal preco, int estoque){
    verificarProduto(sku, nome, preco, estoque);
    this.sku = sku;
    this.nome = nome; 
    this.preco = preco;
    this.estoque = estoque;
}

private static void verificarProduto(String sku, String nome, BigDecimal preco, int estoque){
    
    if (sku == null || sku.isBlank()) {
        throw new IllegalArgumentException("Produto não pode receber ter identificador nulo ou vazio");
    }
    if (nome == null || nome.isBlank()) {
        throw new IllegalArgumentException("Produto não pode receber ter nome nulo ou vazio");
    }
    
    if (preco == null || preco.compareTo(BigDecimal.ZERO) <= 0) {
        throw new IllegalArgumentException("Produto não pode receber preco nulo ou menor ou igual a zero");
        
    }

    if (estoque < 0) {
        throw new IllegalArgumentException("Produto não pode ter estoque negativo");
    }
    
}

public String sku(){
    return sku;    
}

public String nome(){
    return nome;
}

public BigDecimal preco(){
    return preco;
}

public int estoque(){
    return estoque;
}

public void baixarEstoque(int quantidade) {
    if (quantidade <= 0) {
        throw new IllegalArgumentException("Quantidade deve ser positiva");
    }

    if (quantidade > estoque) {
        throw new IllegalArgumentException("Estoque insuficiente");
    }

    estoque -= quantidade;
    }
}