package Dia4.Collectionsgenericsecomplexidade;

import java.util.HashMap;
import java.util.Map;

public class RepositorioProduto{
    private static final HashMap<String, Produto> produtos = new HashMap<>();
        
    // private final Map<String, Produto> produtos = new HashMap<>();
    
    public void cadastrar(Produto produto) {
        
        if (produtos.putIfAbsent(produto.sku(), produto) != null) {
            throw new IllegalArgumentException("Já existe um produto com o mesmo SKU");
        }
    }
    
    public Produto buscarPorSku(String sku) {
        return produtos.get(sku);
    }
}

