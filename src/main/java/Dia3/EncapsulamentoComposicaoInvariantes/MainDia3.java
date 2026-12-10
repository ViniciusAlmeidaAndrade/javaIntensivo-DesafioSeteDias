package Dia3.EncapsulamentoComposicaoInvariantes;

public class MainDia3 {
    public static void main(String[] args){
        
        Pedido pedido = new Pedido();
        Item item1 = new Item("Batata frita", 2);
        Item item2 = new Item("Hamburguer", 4);
        
        pedido.adicionar(item1);
        pedido.adicionar(item2);

        System.out.println("Pedido " + pedido.itens());
    }
}
