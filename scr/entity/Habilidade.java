package entity;

public class Habilidade {

    private String nome;
    private String nivel;

    public Habilidade(String nome, String nivel) {
        this.nome = nome;
        this.nivel = nivel;
    }

    public String getNome() { return nome; }
    public String getNivel() { return nivel; }

    public boolean validarNivelHabilidade() {
        return true;
    }
}
