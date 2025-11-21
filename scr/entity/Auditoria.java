package entity;

public class Auditoria {

    public void registrarAprovacao() {
        System.out.println("[Auditoria] Ação de aprovação registrada.");
    }

    public void registrarReprovacao() {
        System.out.println("[Auditoria] Ação de reprovação registrada.");
    }

    public void atualizarFluxoAuditoria() {
        System.out.println("[Auditoria] Fluxo de auditoria atualizado.");
    }
}
