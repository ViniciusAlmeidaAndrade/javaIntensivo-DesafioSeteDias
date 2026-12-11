package Dia3.InterfacesPolimorfismoeAbstracao;

class NotificacaoSMS extends  Notificacao{

    @Override
    String formatar(String mensagem){
        return ("Mensagem SMS");
    }
}
