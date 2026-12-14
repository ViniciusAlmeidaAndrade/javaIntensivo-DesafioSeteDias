package Dia4.Collectionsgenericsecomplexidade;

import java.math.BigDecimal;

public class MainDia4 {
    public static void main(String[] args) {
        RepositorioProduto repositorio = new RepositorioProduto();
        Produto produto1 = new Produto("", "Produto 1", new BigDecimal("100.00"));
        Produto produto2 = new Produto("SKU124", "Produto 2", new BigDecimal("200.00"));

        repositorio.cadastrar(produto1);
        repositorio.cadastrar(produto2);

        Produto buscado = repositorio.buscarPorSku("SKU123");
        System.out.println(buscado);
    }
}

