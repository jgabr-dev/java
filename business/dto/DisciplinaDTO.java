package business.dto;

public class DisciplinaDTO {
    private int codigo;
    private String nome;

    public DisciplinaDTO(int codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "DisciplinaDTO [codigo=" + codigo + ", nome=" + nome + "]";
    }
}