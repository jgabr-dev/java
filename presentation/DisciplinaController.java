package presentation;

import business.DisciplinaService;
import business.EstudanteService;
import business.PrinterService;
import business.ReaderService;
import business.dto.DisciplinaDTO;
import business.dto.EstudanteDTO;

public class DisciplinaController {
    DisciplinaService disciplinaService;
    EstudanteService estudanteService;
    PrinterService printer;
    ReaderService reader;

    public DisciplinaController(DisciplinaService disciplinaService, EstudanteService estudanteService,
            PrinterService printer, ReaderService reader) {
        this.disciplinaService = disciplinaService;
        this.estudanteService = estudanteService;
        this.printer = printer;
        this.reader = reader;
    }

    public void adicionar() {
        int codigo = reader.lerInt("Código: ");
        String nome = reader.lerString("Nome: ");
        DisciplinaDTO dto = new DisciplinaDTO(codigo, nome);
        disciplinaService.adicionar(dto);
        printer.print("Disciplina adicionada com sucesso");
    }

    public void editar() {
        int codigo = reader.lerInt("Código da disciplina: ");
        String nome = reader.lerString("Novo nome: ");
        disciplinaService.editar(codigo, nome);
        printer.print("Disciplina editada com sucesso");
    }

    public void remover() {
        int codigo = reader.lerInt("Código da disciplina: ");
        disciplinaService.remover(codigo);
        printer.print("Disciplina removida com sucesso");
    }

    public void adicionarEstudante() {
        int codigoDisciplina = reader.lerInt("Código da disciplina: ");
        int matriculaEstudante = reader.lerInt("Matrícula do estudante: ");
        EstudanteDTO estudanteDTO = estudanteService.buscarPorMatricula(matriculaEstudante);
        disciplinaService.adicionarEstudanteNaDisciplina(codigoDisciplina, estudanteDTO);
        printer.print("Estudante adicionado à disciplina com sucesso");
    }

    public void removerEstudante() {
        int codigoDisciplina = reader.lerInt("Código da disciplina: ");
        int matriculaEstudante = reader.lerInt("Matrícula do estudante: ");
        disciplinaService.removerEstudanteDaDisciplina(codigoDisciplina, matriculaEstudante);
        printer.print("Estudante removido da disciplina com sucesso");
    }
    
    public void listarTudo() {
        disciplinaService.listarTudo();
    }
}