package Dia7.miniOrder.portas;

import java.util.List;
import java.util.Optional;

import Dia7.miniOrder.dominio.Produto;

public interface Catalogo {
    Produto cadastrarProdutos(Produto produto);
    Optional<Produto> buscarProdutoSku(String sku);
    List<Produto> listar();
}