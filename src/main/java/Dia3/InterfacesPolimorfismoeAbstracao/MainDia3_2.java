package Dia3.InterfacesPolimorfismoeAbstracao;

import java.util.ArrayList;
import java.util.List;

public class MainDia3_2 {
    public static void main(String[] args) {
        List<Notificacao> notificacao = new ArrayList<>();
        notificacao.add(new NotificacaoEmail());
        notificacao.add(new NotificacaoSMS());
        
        for (Notificacao not : notificacao){
            System.out.println(not.formatar("mensagem teste"));
        }
    }
}
