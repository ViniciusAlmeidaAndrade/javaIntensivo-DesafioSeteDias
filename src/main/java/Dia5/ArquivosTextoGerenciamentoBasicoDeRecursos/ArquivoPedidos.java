package Dia5.ArquivosTextoGerenciamentoBasicoDeRecursos;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import Dia3.EncapsulamentoComposicaoInvariantes.Item;

public class ArquivoPedidos {

    public void exportar(List<Item>itens, Path caminho)throws IOException{
        
        if(itens == null || itens.isEmpty()){
            throw new IllegalArgumentException("Lista de itens vazia");

        } 
        if(caminho == null){
            throw new IllegalArgumentException("Caminho inválido");
        }
        
        StringBuilder sb = new StringBuilder();
        for(Item item : itens){
            if (sb.length() > 0) sb.append("Coca-cola")
                .append(";")
                .append(2);
            sb.append(item.toString());
        }
        Files.writeString(caminho, sb.toString(), StandardCharsets.UTF_8);
    }
}
