package business.dto;

public class EstudanteDTO {
    private int matricula;
    private String nome;

    public EstudanteDTO(int matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "EstudanteDTO [matricula=" + matricula + ", nome=" + nome + "]";
    }
}