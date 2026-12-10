package Dia1.OrientaçãoaObjetosDesdeOPrimeiroPrograma;

final class Produto {
    private final String nome;
    private int estoque;
    Produto(String nome, int estoque) {
        if (nome == null || nome.isBlank() || estoque < 0)
            throw new IllegalArgumentException("Produto inválido");
        this.nome = nome;
        this.estoque = estoque;
    }
    public void reservar(int quantidade) {
        if (quantidade <= 0 || quantidade > estoque)
            throw new IllegalArgumentException("Reserva inválida");
        estoque -= quantidade;
    }
    public int getEstoque() { return estoque; }
    public String getNome() { return nome; }
}