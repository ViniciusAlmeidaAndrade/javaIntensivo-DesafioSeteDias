package Dia5.ArquivosTextoGerenciamentoBasicoDeRecursos;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import Dia3.EncapsulamentoComposicaoInvariantes.Item;
import Dia3.EncapsulamentoComposicaoInvariantes.Pedido;

public class MainDia5_2 {
    public static void main(String[] args) throws IOException {
        Pedido pedido = new Pedido();
        pedido.adicionar(new Item("Coca-cola", 2));
        pedido.adicionar(new Item("Pepsi", 3));
        
        List <Item> itens = pedido.itens();
        Path path = Path.of("pedidos.txt");
        
        ArquivoPedidos arquivo = new ArquivoPedidos();

        arquivo.exportar(itens, path);
        arquivo.importar(path);

        List<Item> itensImportados = arquivo.importar(path);

        for (Item item : itensImportados) {
            System.out.println(item.nome() + " - " + item.quantidade());
        }
    }
}
