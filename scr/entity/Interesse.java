package entity;

public class Interesse {

    private String nome;
    private String categoria;

    public Interesse(String nome, String categoria) {
        this.nome = nome;
        this.categoria = categoria;
    }

    public String getNome() { return nome; }
    public String getCategoria() { return categoria; }

    public boolean validarCategoriaPermitida() {
        return true;
    }
}
