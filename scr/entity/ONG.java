package entity;

public class ONG {

    private long id;
    private String nome;

    public ONG(long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public long getId() { return id; }
    public String getNome() { return nome; }

    public boolean validarDisponibilidadeONG() {
        return true;
    }
}
