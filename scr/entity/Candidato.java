package entity;

public class Candidato {

    private String cpf;
    private String email;
    private String status;

    public Candidato(String cpf, String email) {
        this.cpf = cpf;
        this.email = email;
        this.status = "Pendente";
    }

    public String getCpf() { return cpf; }
    public String getEmail() { return email; }
    public String getStatus() { return status; }

    public boolean verificarIntegridadeDados() {
        return cpf != null && !cpf.isBlank() &&
               email != null && !email.isBlank();
    }

    public boolean verificarPendenciasDocumentais() {
        return false;
    }

    public String verificarStatusAtual() {
        return status;
    }

    public void atualizarStatus(String novoStatus) {
        this.status = novoStatus;
    }

    public void registrarAprovacao() {
        this.status = "Aprovado";
    }

    public void registrarReprovacao() {
        this.status = "Reprovado";
    }
}
