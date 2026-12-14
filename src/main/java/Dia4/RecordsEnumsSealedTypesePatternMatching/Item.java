package Dia4.RecordsEnumsSealedTypesePatternMatching;

import java.math.BigDecimal;

record Item(String sku, int quantidade, BigDecimal preco){
    Item{
        if (sku == null || sku.isBlank() || quantidade < 1) {
            throw new IllegalArgumentException("Item Invalido");
        }
        if (preco == null || preco.compareTo(BigDecimal.ZERO) < 0) {
        throw new IllegalArgumentException("Preço do produto não pode ser vazio ou menor que 0. Insira um preço valido");
        }
    }
}