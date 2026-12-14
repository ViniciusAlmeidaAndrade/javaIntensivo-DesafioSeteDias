package Dia5.ArquivosTextoGerenciamentoBasicoDeRecursos;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import Dia3.EncapsulamentoComposicaoInvariantes.Pedido;
import Dia3.EncapsulamentoComposicaoInvariantes.Item;

public class MainDia5_2 {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        
        List <Item> itens = pedido.itens();
        Path path = Paths.of("pedidos.txt");
        
        ArquivoPedidos arquivo = new ArquivoPedidos();

        arquivo.exportar(itens, path);
        
    }
}
