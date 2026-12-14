package Dia4.RecordsEnumsSealedTypesePatternMatching;

import java.math.BigDecimal;

public class MainDia4_2 {
    public static void main(String[] args) {
        Item item = new Item("SKU001", 1, new BigDecimal("10.00"));
        Pagamento pagamento = Pagamento.avaliar(item.preco(), new BigDecimal("10.00"));

        String mensagem = switch (pagamento) {
            case APROVADO -> "Transação aprovada";
            case NEGADO -> "Pagamento Insuficiente";
            case PENDENTE -> "Aguardando pagamento...";
        };

        System.out.println(mensagem);
    }
}
