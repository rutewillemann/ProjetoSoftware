package entity;

public class EmailService {

    public void enviarEmailAprovacao(String email) {
        System.out.println("[Email] Enviado e-mail de aprovação para: " + email);
    }

    public void enviarEmailCredenciais(String email, String senha) {
        System.out.println("[Email] Enviado e-mail com credenciais para: "
                + email + " (senha: " + senha + ")");
    }

    public void enviarEmailReprovacao(String email) {
        System.out.println("[Email] Enviado e-mail de reprovação para: " + email);
    }
}
