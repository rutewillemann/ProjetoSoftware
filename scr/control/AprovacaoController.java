package control;

import entity.*;
import memory.BancoMemoria;

import java.util.*;

public class AprovacaoController {

    private Recomendacao recomendacao = new Recomendacao();
    private Credenciais credenciais = new Credenciais();
    private Auditoria auditoria = new Auditoria();
    private EmailService emailService = new EmailService();

    private Map<String, String> senhaPorCpf = new HashMap<>();

    public List<Candidato> solicitarCandidatosPendentes() {
        List<Candidato> pendentes = new ArrayList<>();
        for (Candidato c : BancoMemoria.candidatos) {
            if ("Pendente".equals(c.getStatus())) {
                pendentes.add(c);
            }
        }
        return pendentes;
    }

    public Candidato solicitarDetalhesCandidato(String cpf) {
        return encontrarCandidato(cpf);
    }

    public List<ONG> aprovarCandidato(String cpf) {

        Candidato cand = encontrarCandidato(cpf);
        if (cand == null) return List.of();

        // Do DS:
        cand.verificarIntegridadeDados();
        cand.verificarPendenciasDocumentais();

        Perfil perfil = BancoMemoria.perfis.get(cpf);

        perfil.validarConsistenciaPerfil();
        perfil.listarHabilidades().forEach(Habilidade::validarNivelHabilidade);
        perfil.listarInteresses().forEach(Interesse::validarCategoriaPermitida);

        List<ONG> disponiveis = new ArrayList<>();
        for (ONG o : BancoMemoria.ongs) {
            if (o.validarDisponibilidadeONG()) {
                disponiveis.add(o);
            }
        }

        BancoMemoria.campanhas.forEach(Campanha::validarLimitesVagas);

        return disponiveis;
    }

    public void registrarRecomendacoes(String cpf, ONG ong) {
        recomendacao.verificarDuplicidadeRecomendacao();
        recomendacao.validarRegrasRecomendacao();
        recomendacao.salvar();
    }

    public void gerarCredenciais(String cpf) {
        Candidato cand = encontrarCandidato(cpf);
        String senha = credenciais.gerarSenhaTemporaria();
        credenciais.criarLoginSenha(cand.getEmail(), senha, credenciais.gerarTokenVerificacao());
        senhaPorCpf.put(cpf, senha);
    }

    public void enviarEmailAprovacao(String cpf) {
        emailService.enviarEmailAprovacao(encontrarCandidato(cpf).getEmail());
    }

    public void enviarEmailCredenciais(String cpf) {
        emailService.enviarEmailCredenciais(
                encontrarCandidato(cpf).getEmail(),
                senhaPorCpf.get(cpf)
        );
    }

    public void reprovarCandidato(String cpf, String motivo) {
        Candidato cand = encontrarCandidato(cpf);
        cand.registrarReprovacao();
        System.out.println("\n[Reprovação] Motivo: " + motivo);
    }

    public void enviarEmailReprovacao(String cpf) {
        emailService.enviarEmailReprovacao(encontrarCandidato(cpf).getEmail());
    }

    public void atualizarFluxoAuditoria() {
        auditoria.atualizarFluxoAuditoria();
    }


    private Candidato encontrarCandidato(String cpf) {
        for (Candidato c : BancoMemoria.candidatos) {
            if (c.getCpf().equals(cpf)) return c;
        }
        return null;
    }
}
