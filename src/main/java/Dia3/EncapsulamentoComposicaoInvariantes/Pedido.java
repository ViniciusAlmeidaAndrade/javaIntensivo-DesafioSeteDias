package Dia3.EncapsulamentoComposicaoInvariantes;
import java.util.List;
import java.util.ArrayList;

public class Pedido {
    private List<Item> itens;
    private boolean confirmado;

    public Pedido() {
        this.itens = new ArrayList<>();
        this.confirmado = false;
    }

    public void adicionar(Item itens) {
        if(itens == null){
            throw new IllegalArgumentException("Adicione ao menos 1 item");
        }
        if(confirmado) {
            throw new IllegalStateException("Pediido já foi confirmado");
        }
        this.itens.add(itens);
    }
    
    public void confirmar() {
        if(itens == null || itens.isEmpty()){
            throw new IllegalStateException("Vazio");
        }
        this.confirmado = true;
    }

    public List<Item> itens() {
        return List.copyOf(itens);
    }
}
