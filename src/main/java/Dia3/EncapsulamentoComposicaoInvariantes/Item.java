package Dia3.EncapsulamentoComposicaoInvariantes;

public record Item (String nome, int quantidade){

    public Item {
        if(quantidade <= 0) {
            throw new IllegalArgumentException("Adicione uma quantidade positiva");
        }
    }
}
