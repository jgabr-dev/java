package business;

import java.util.List;
import java.util.stream.Collectors;

import business.dto.DisciplinaDTO;
import business.dto.EstudanteDTO;
import model.Disciplina;
import model.DisciplinaRepository;
import model.Estudante;

public class DisciplinaService {
    DisciplinaRepository repository;
    PrinterService printer;
    ValidacaoService validador;

    public DisciplinaService(DisciplinaRepository repository, PrinterService printer, ValidacaoService validador) {
        this.repository = repository;
        this.printer = printer;
        this.validador = validador;
    }

    public void adicionar(DisciplinaDTO dto) {
        if (!validador.numeroPositivo(dto.getCodigo()) || !validador.textoNaoVazio(dto.getNome())) {
            printer.print("Dados inválidos para disciplina.");
            return;
        }
        repository.adicionar(new Disciplina(dto.getCodigo(), dto.getNome()));
        printer.print("Disciplina adicionada com sucesso.");
    }

    public void editar(int codigo, String novoNome) {
        if (!validador.textoNaoVazio(novoNome)) {
            printer.print("Nome inválido.");
            return;
        }
        repository.editar(codigo, novoNome);
        printer.print("Disciplina editada com sucesso.");
    }

    public void remover(int codigo) {
        repository.remover(codigo);
        printer.print("Disciplina removida com sucesso.");
    }

    public void listarTudo() {
        List<Disciplina> disciplinas = repository.listar();
        if (disciplinas.isEmpty()) {
            printer.print("Nenhuma disciplina cadastrada.");
            return;
        }
        for (Disciplina disciplina : disciplinas) {
            DisciplinaDTO dto = new DisciplinaDTO(disciplina.getCodigo(), disciplina.getNome());
            printer.print(dto.toString());
            List<Estudante> estudantes = repository.getEstudantes();
            if (estudantes == null || estudantes.isEmpty()) {
                printer.print("  Nenhum estudante matriculado.");
            } else {
                printer.print("  Estudantes:");
                for (Estudante estudante : estudantes) {
                    EstudanteDTO estudanteDTO = new EstudanteDTO(estudante.getMatricula(), estudante.getNome());
                    printer.print("    " + estudanteDTO.toString());
                }
            }
            printer.print("");
        }
    }

    public void adicionarEstudanteNaDisciplina(int codigoDisciplina, EstudanteDTO estudanteDTO) {
        Disciplina disciplina = repository.buscarPorCodigo(codigoDisciplina);

        if (disciplina == null) {
            printer.print("Disciplina não encontrada.");
            return;
        }

        List<Estudante> estudantes = repository.getEstudantes();

        for (Estudante e : estudantes) {
            if (e.getMatricula() == estudanteDTO.getMatricula()) {
                printer.print("Estudante já matriculado nesta disciplina.");
                return;
            }
        }

        Estudante estudante = new Estudante(estudanteDTO.getMatricula(), estudanteDTO.getNome());
        estudantes.add(estudante);
        printer.print("Estudante adicionado à disciplina com sucesso.");
    }

    public void removerEstudanteDaDisciplina(int codigoDisciplina, int matriculaEstudante) {
        Disciplina disciplina = repository.buscarPorCodigo(codigoDisciplina);

        if (disciplina == null) {
            printer.print("Disciplina não encontrada.");
            return;
        }

        List<Estudante> estudantes = repository.getEstudantes();

        for (Estudante e : estudantes) {
            if (e.getMatricula() == matriculaEstudante) {
                estudantes.remove(e);
                printer.print("Estudante removido da disciplina com sucesso.");
                return;
            }
        }

        printer.print("Estudante não está matriculado nesta disciplina.");
    }

    public DisciplinaDTO buscarPorCodigo(int codigo) {
        Disciplina disciplina = repository.buscarPorCodigo(codigo);
        if (disciplina != null) {
            return new DisciplinaDTO(disciplina.getCodigo(), disciplina.getNome());
        }
        return null;
    }

    public List<DisciplinaDTO> listarDTOs() {
        return repository.listar().stream()
            .map(d -> new DisciplinaDTO(d.getCodigo(), d.getNome()))
            .collect(Collectors.toList());
    }

}




