package entity;

import java.util.UUID;

public class Credenciais {

    public boolean loginDisponivel() {
        return true;
    }

    public String gerarSenhaTemporaria() {
        return UUID.randomUUID().toString().substring(0, 8);
    }

    public String gerarTokenVerificacao() {
        return UUID.randomUUID().toString();
    }

    public void criarLoginSenha(String login, String senha, String token) {
        System.out.println("[Credenciais] Login criado: " + login);
        System.out.println("[Credenciais] Token: " + token);
    }
}
