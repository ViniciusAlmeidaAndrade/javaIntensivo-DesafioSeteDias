package Dia6.LambdasStreamsOptionaleImutabilidade;

import java.math.BigDecimal;

record Venda(String categoria, BigDecimal total) {

    public Venda {
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("Categoria inválida");
        }
        if (total == null || total.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Total inválido");
        }
    }

}

    