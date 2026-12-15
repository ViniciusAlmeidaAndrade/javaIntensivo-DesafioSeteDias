package Dia5.ArquivosTextoGerenciamentoBasicoDeRecursos;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import Dia3.EncapsulamentoComposicaoInvariantes.Item;

public class ArquivoPedidos {

    public void exportar(List<Item>itens, Path caminho)throws IOException{
        
        if(itens.isEmpty()){
            throw new IllegalArgumentException("Lista de itens vazia");

        } 
        if(caminho == null){
            throw new IllegalArgumentException("Caminho inválido");
        }
        
        StringBuilder sb = new StringBuilder();
        for(Item item : itens){
            if (sb.length() > 0) sb.append(System.lineSeparator());
            sb.append(item.nome())
            .append(";")
            .append(item.quantidade());
        }
        Files.writeString(caminho, sb.toString(), StandardCharsets.UTF_8);
    }

    public List<Item> importar(Path caminho) throws IOException {
        
        List<String> linhas = Files.readAllLines(caminho, StandardCharsets.UTF_8);
        
        List<Item> armazenarItens = new ArrayList<>();

        for (String linha : linhas) {
            if (linha.isBlank()){
                throw new IllegalArgumentException("Lista vazia");
            }
        
            String[] partes = linha.split(";");

            if (partes.length != 2) {
                throw new IllegalArgumentException("Linha inválida");
            }

            String nome = partes[0];
            int qtd = Integer.parseInt(partes[1]);
            Item item = new Item(nome, qtd);
            armazenarItens.add(item);
        }
        return armazenarItens;
    }
}
