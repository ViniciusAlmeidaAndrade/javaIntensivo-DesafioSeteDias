package Dia4.Collectionsgenericsecomplexidade;

public class MainDia4 {
    public static void main(String[] args) {
        RepositorioProduto repositorio = new RepositorioProduto();
        Produto produto1 = new Produto("SKU123", "Produto 1", 100.0);
        Produto produto2 = new Produto("SKU124", "Produto 2", 200.0);

        repositorio.cadastrar(produto1);
        repositorio.cadastrar(produto2);

        Produto buscado = repositorio.buscarPorSku("SKU123");
        System.out.println(buscado);
    }
}
