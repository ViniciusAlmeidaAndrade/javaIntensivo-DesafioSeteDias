package Dia5.ArquivosTextoGerenciamentoBasicoDeRecursos;

import java.nio.file.Path;
import java.util.List;

import Dia3.EncapsulamentoComposicaoInvariantes.Pedido;
import Dia3.EncapsulamentoComposicaoInvariantes.Item;

public class MainDia5_2 {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        pedido.adicionar(new Item("Coca-cola", 2));
        pedido.adicionar(new Item("Pepsi", 3));
        
        List <Item> itens = pedido.itens();
        Path path = Path.of("pedidos.txt");
        
        ArquivoPedidos arquivo = new ArquivoPedidos();

        arquivo.exportar(itens, path);
    }
}
