package boundary;

import control.AprovacaoController;
import entity.Candidato;
import entity.ONG;

import java.util.List;
import java.util.Scanner;

public class TelaAprovacao {

    private AprovacaoController controller = new AprovacaoController();
    private Scanner input = new Scanner(System.in);

    public void abrirTelaAprovacao() {

        System.out.println("=== UC003 — Aprovar Afiliação ===");

        List<Candidato> pendentes = controller.solicitarCandidatosPendentes();

        if (pendentes.isEmpty()) {
            System.out.println("\nNenhum candidato pendente.");
            return;
        }

        System.out.println("\nCandidatos pendentes:");
        for (Candidato c : pendentes) {
            System.out.println("- " + c.getCpf() + " | " + c.getEmail());
        }

        System.out.print("\nDigite o CPF do candidato: \n>  ");
        String cpf = input.nextLine();

        Candidato cand = controller.solicitarDetalhesCandidato(cpf);
        System.out.println("\nDetalhes: " + cand.getEmail() + " | Status: " + cand.getStatus());

        System.out.print("\nAprovar (A) ou Reprovar (R)? \n> ");
        String opc = input.nextLine();

        if (opc.equalsIgnoreCase("A")) {
            fluxoAprovacao(cpf);
        } else {
            fluxoReprovacao(cpf);
        }
    }

    private void fluxoAprovacao(String cpf) {

        List<ONG> ongs = controller.aprovarCandidato(cpf);

        if (ongs.isEmpty()) {
            System.out.println("\nNenhuma ONG disponível.");
            return;
        }

        System.out.println("\nONGs disponíveis:");
        for (int i = 0; i < ongs.size(); i++) {
            System.out.println((i+1) + " - " + ongs.get(i).getNome());
        }

        System.out.print("\nEscolha o número da ONG: \n>  ");
        int index = Integer.parseInt(input.nextLine()) - 1;
        ONG ong = ongs.get(index);

        controller.registrarRecomendacoes(cpf, ong);
        controller.gerarCredenciais(cpf);
        controller.enviarEmailAprovacao(cpf);
        controller.enviarEmailCredenciais(cpf);
        controller.atualizarFluxoAuditoria();

        System.out.println("--- Candidato aprovado com sucesso! ---");
    }

    private void fluxoReprovacao(String cpf) {
        System.out.print("\nMotivo da reprovação: \n>  ");
        String motivo = input.nextLine();

        controller.reprovarCandidato(cpf, motivo);
        controller.enviarEmailReprovacao(cpf);
        controller.atualizarFluxoAuditoria();

        System.out.println("--- Candidato reprovado. ---");
    }
}
