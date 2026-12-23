package Dia7.miniOrder.infra;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import Dia7.miniOrder.dominio.Produto;
import Dia7.miniOrder.portas.Catalogo;


public class CatalogoEmMemoria implements Catalogo{
    private final  Map<String, Produto> produtos = new HashMap<>();

    @Override
    public Produto cadastrar(Produto produto){

        Produto produtoExistente = produtos.putIfAbsent(produto.sku(), produto);

        if (produtoExistente != null) {
            throw new IllegalArgumentException("SKU já cadastrado");
        }
        return produtos.putIfAbsent(produto.sku(), produto);
    }

    @Override
    public Optional<Produto> buscarProdutoSku(String sku){
        return Optional.ofNullable(produtos.get(sku));
    }
    
    @Override
    public List<Produto> listar(){
        return List.copyOf(produtos.values());
    }

}
