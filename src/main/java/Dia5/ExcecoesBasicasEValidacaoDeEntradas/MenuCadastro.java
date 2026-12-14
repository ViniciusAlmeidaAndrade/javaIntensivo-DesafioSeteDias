package Dia5.ExcecoesBasicasEValidacaoDeEntradas;

import java.math.BigDecimal;

public class MenuCadastro {

    private final String nome;
    private final BigDecimal preco;
    private final int estoque;

    public MenuCadastro (String nome, BigDecimal preco, int estoque){
        validadorMenuCadastro(nome, preco, estoque);
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }
    private void validadorMenuCadastro(String nome, BigDecimal preco, int estoque) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do produto não pode ser vazio ou nulo. Insira um nome valido");
        }
        System.out.println("Nome valido");
        if (preco == null || preco.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Preço do produto não pode ser vazio ou menor que 0. Insira um preço valido");
        }
        System.out.println("Preco valido");
        if (estoque < 0) {
            throw new IllegalArgumentException("Produto inválido");
        }
        System.out.println("Estoque valido");
    }   

    public String getNome() { return nome; }
    
    public BigDecimal getpreco() { return preco; }
    
    public int getEstoque() { return estoque; }
}
