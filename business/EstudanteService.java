package business;

import business.dto.EstudanteDTO;
import model.Estudante;
import model.EstudanteRepository;

public class EstudanteService {
    EstudanteRepository repository;
    PrinterService printer;
    ValidacaoService validador;

    public EstudanteService(PrinterService printer, EstudanteRepository repository, ValidacaoService validador) {
        this.printer = printer;
        this.repository = repository;
        this.validador = validador;
    }

    public void adicionar(EstudanteDTO dto) {
        repository.adicionar(new Estudante(dto.getMatricula(), dto.getNome()));
    }

    public void editar(int id, String nome) {
        repository.editar(id, nome);
    }

    public void remover(int id) {
        repository.remover(id);
    }

    public void listar() {
        for (Estudante e : repository.listar()) {
            EstudanteDTO dto = new EstudanteDTO(e.getMatricula(), e.getNome());
            printer.print(dto.toString());
        }
    }

    public EstudanteDTO buscarPorMatricula(int matricula) {
        Estudante e = repository.buscarPorMatricula(matricula);
        if (e != null) {
            return new EstudanteDTO(e.getMatricula(), e.getNome());
        }
        return null;
    }
}

