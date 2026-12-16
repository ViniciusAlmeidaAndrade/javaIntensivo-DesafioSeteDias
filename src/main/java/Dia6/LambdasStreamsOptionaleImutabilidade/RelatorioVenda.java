package Dia6.LambdasStreamsOptionaleImutabilidade;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RelatorioVenda {
    public List<Venda> filtarValorVenda(List<Venda> vendas) {
        List<Venda> resultado = vendas.stream()
            .filter(venda -> venda.total().compareTo(new BigDecimal("200.00")) >= 0)
            .toList();
        return resultado;
    }

    public List<String> nomesCategorias(List<Venda> vendas){
        List<String> nomes = vendas.stream()
            .map(nome -> nome.categoria())
            .toList();
        return nomes;
    }

    public List<String> categoriasValores(List<Venda> vendas){
        List<String> valor = vendas.stream()
        .filter(venda -> venda.total().compareTo(new BigDecimal("100.00")) >= 0)
        .map(nome -> nome.categoria() + " - " + nome.total())
        .toList();
        
        return valor; 
    }

    public BigDecimal calcularTotal(List<Venda> vendas){
        return vendas.stream()
        .map(venda -> venda.total())
        .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<String, List<Venda>> agruparPorCategoria(List<Venda> vendas){
        return vendas.stream()
        .collect(Collectors.groupingBy(Venda::categoria));
    }

    public Optional<Venda> vendaMaiorValor(List<Venda> vendas){
        return vendas.stream()
        .max(Comparator.comparing (Venda::total));
    }

    public Stream<Venda> ordenarValor(List<Venda> vendas){
        return vendas.stream()
        .sorted(Comparator.comparing (Venda::total));
    }
}
