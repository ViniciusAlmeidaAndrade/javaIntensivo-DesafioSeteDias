package Dia4.Collectionsgenericsecomplexidade;

import java.math.BigDecimal;

public record Produto(String sku, String nome, BigDecimal preco) {

    public Produto {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("Insira um indentificador valido");
        }
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do produto não pode ser vazio ou nulo. Insira um nome valido");
        }
        if (preco == null || preco.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Preço do produto não pode ser vazio ou menor que 0. Insira um preço valido");
        }
    }
}
