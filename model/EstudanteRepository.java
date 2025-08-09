package model;

import java.util.ArrayList;
import java.util.List;

public class EstudanteRepository {
    List<Estudante> estudantes = new ArrayList<>();

    public void adicionar(Estudante estudante) {
        estudantes.add(estudante);
    }

    public void editar(int matricula, String novoNome) {
        for (Estudante e : estudantes) {
            if (e.getMatricula() == matricula) {
                e.setNome(novoNome);
                break;
            }
        }
    }

    public void remover(int matricula) {
        estudantes.removeIf(e -> e.getMatricula() == matricula);
    }

    public List<Estudante> listar() {
        return estudantes;
    }

    public Estudante buscarPorId(int matricula) {
        for (Estudante e : estudantes) {
            if (e.getMatricula() == matricula) return e;
        }
        return null;
    }
public Estudante buscarPorMatricula(int matricula) {
    for (Estudante e : estudantes) {
        if (e.getMatricula() == matricula) {
            return e;
        }
    }
    return null;
}
}


