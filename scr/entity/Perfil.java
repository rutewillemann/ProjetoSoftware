package entity;

import java.util.List;

public class Perfil {

    private Candidato candidato;
    private List<Habilidade> habilidades;
    private List<Interesse> interesses;

    public Perfil(Candidato candidato,
                  List<Habilidade> habilidades,
                  List<Interesse> interesses) {
        this.candidato = candidato;
        this.habilidades = habilidades;
        this.interesses = interesses;
    }

    public Candidato getCandidato() { return candidato; }
    public List<Habilidade> listarHabilidades() { return habilidades; }
    public List<Interesse> listarInteresses() { return interesses; }

    public boolean validarConsistenciaPerfil() {
        return habilidades != null && !habilidades.isEmpty()
            && interesses != null && !interesses.isEmpty();
    }
}
