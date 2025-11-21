package entity;

public class Campanha {

    private long id;
    private String descricao;

    public Campanha(long id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }

    public long getId() { return id; }

    public String getDescricao() { return descricao; }

    public boolean validarLimitesVagas() {
        return true;
    }
}
