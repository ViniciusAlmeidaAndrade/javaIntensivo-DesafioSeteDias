package Dia3.InterfacesPolimorfismoeAbstracao;

class NotificacaoEmail extends Notificacao {

    @Override
    String formatar(String mensagem) {
        return ("Mensagem de email");
    }
}