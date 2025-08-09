package presentation;

import business.EstudanteService;
import business.PrinterService;
import business.ReaderService;
import business.dto.EstudanteDTO;

public class EstudanteController {
    EstudanteService estudanteService;
    PrinterService printer;
    ReaderService reader;

    public EstudanteController(EstudanteService estudanteService, PrinterService printer, ReaderService reader) {
        this.estudanteService = estudanteService;
        this.printer = printer;
        this.reader = reader;
    }

    public void adicionar() {
        int matricula = reader.lerInt("Matricula: ");
        String nome = reader.lerString("Nome do Estudante: ");
        EstudanteDTO dto = new EstudanteDTO(matricula, nome);
        estudanteService.adicionar(dto);
        printer.print("Estudante adicionado com sucesso");
    }

    public void editar() {
        int matricula = reader.lerInt("Matrícula do Estudante: ");
        String nome = reader.lerString("Novo nome: ");
        estudanteService.editar(matricula, nome);
        printer.print("Estudante editado com sucesso");
    }

    public void remover() {
        int matricula = reader.lerInt("Matrícula do Estudante: ");
        estudanteService.remover(matricula);
        printer.print("Estudante removido com sucesso");
    }

    public void listar() {
        printer.print("Estudantes cadastrados:");
        estudanteService.listar();
    }
}