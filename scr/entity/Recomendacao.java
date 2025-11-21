package entity;

public class Recomendacao {

    public boolean verificarDuplicidadeRecomendacao() {
        return false;
    }

    public boolean validarRegrasRecomendacao() {
        return true;
    }

    public void salvar() {
        System.out.println("\n[Recomendacao] Recomendação salva.");
    }
}
