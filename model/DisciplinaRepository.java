package model;


import java.util.ArrayList;
import java.util.List;

public class DisciplinaRepository {
    List<Disciplina> disciplinas = new ArrayList<>();
    List<Estudante> estudantes = new ArrayList<>();
    


    public List<Estudante> getEstudantes() {
    return estudantes;
}
    public void adicionar(Disciplina disciplina) {
        disciplinas.add(disciplina);
    }

    public void editar(int codigo, String novoNome) {
        for (Disciplina d : disciplinas) {
            if (d.getCodigo() == codigo) {
                d.setNome(novoNome);
                break;
            }
        }
    }

    public void remover(int codigo) {
        disciplinas.removeIf(d -> d.getCodigo() == codigo);
    }

    public List<Disciplina> listar() {
        return disciplinas;
    }


public Disciplina buscarPorCodigo(int codigo) {
    for (Disciplina d : listar()) {
        if (d.getCodigo() == codigo) {
            return d;
        }
    }
    return null;
}


}

