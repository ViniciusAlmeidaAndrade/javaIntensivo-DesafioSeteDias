package Dia6.LambdasStreamsOptionaleImutabilidade;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MainDia6 {
    public static void main(String[] args) {
        
        List<Venda> vendas = List.of(
            new Venda("Alimentação", new BigDecimal("150.00")),
            new Venda("Eletrônicos", new BigDecimal("800.00")),
            new Venda("Alimentação", new BigDecimal("250.00")),
            new Venda("Vestuário", new BigDecimal("90.00"))
        );
        RelatorioVenda relatorio = new RelatorioVenda();
        
        List<Venda> vendasFiltradas = relatorio.filtarValorVenda(vendas);
        
        List<String> categoriasMap = relatorio.nomesCategorias(vendas);
        
        List<String> categoriasValores = relatorio.categoriasValores(vendas);
        
        List<Venda> ordenadas = relatorio.ordenarValor(vendas).collect(Collectors.toList());

        System.out.println("Vendas com total maior ou igual a 200.00: " + vendasFiltradas);
        
        System.out.println("\nNomes das categoria: " + categoriasMap);
        
        System.out.println("\nNomes das categoria e seus valores: " + categoriasValores);
        
        System.out.println("\n valores: " + relatorio.calcularTotal(vendas));
        
        System.out.println("\n Agrupado por categoria: " + relatorio.agruparPorCategoria(vendas));
        
        Optional<Venda> maiorVenda = relatorio.vendaMaiorValor(vendas);

        maiorVenda.ifPresent(venda -> System.out.println("\n Maior valor: " + venda.total()));

        System.out.println("\n Valores ordenados: " + ordenadas);
    }
}
