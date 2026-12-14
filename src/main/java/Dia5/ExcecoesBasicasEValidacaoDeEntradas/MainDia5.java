package Dia5.ExcecoesBasicasEValidacaoDeEntradas;

import java.math.BigDecimal;

public class MainDia5 {
    public static void main(String[] args) {
        
        try {
            MenuCadastro menuCadastro = new MenuCadastro("Coca-cola", new BigDecimal("10"), 1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } 
    }
}
