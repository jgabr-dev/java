package model;

public class Estudante {
    private String nome;
    private int matricula;

    public Estudante(int matricula, String nome) {
        this.nome = nome;
        this.matricula = matricula;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getMatricula() {
        return matricula;
    }
    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
   
    @Override
    public String toString() {
        return "Estudante [nome=" + nome + ", matricula=" + matricula + "]";
    }
    
}
