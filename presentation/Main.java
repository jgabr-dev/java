package presentation;

import business.DisciplinaService;
import business.EstudanteService;
import business.PrinterService;
import business.ReaderService;
import business.ValidacaoService;
import model.DisciplinaRepository;
import model.EstudanteRepository;

public class Main {
    public static void main(String[] args) {
        EstudanteRepository estudanteRepo = new EstudanteRepository();
        PrinterService printer = new PrinterService();
        ValidacaoService validador = new ValidacaoService();
        EstudanteService estudanteService = new EstudanteService(printer, estudanteRepo, validador);

        DisciplinaRepository disciplinaRepo = new DisciplinaRepository();
        ReaderService reader = new ReaderService();
        DisciplinaService disciplinaService = new DisciplinaService(disciplinaRepo, printer, validador);

        EstudanteController estudanteController = new EstudanteController(estudanteService, printer, reader);
        DisciplinaController disciplinaController = new DisciplinaController(disciplinaService, estudanteService, printer, reader);

        int opcao;
        do {
            printer.printLinha();
            printer.print("1 - Adicionar estudante");
            printer.print("2 - Editar estudante");
            printer.print("3 - Remover estudante");
            printer.print("4 - Adicionar disciplina");
            printer.print("5 - Editar disciplina");
            printer.print("6 - Remover disciplina");
            printer.print("7 - Adicionar estudante à disciplina");
            printer.print("8 - Remover estudante da disciplina");
            printer.print("9 - Listar Tudo");
            printer.print("10 - Sair");
            printer.printLinha();

            opcao = reader.lerInt("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> estudanteController.adicionar();
                case 2 -> estudanteController.editar();
                case 3 -> estudanteController.remover();
                case 4 -> disciplinaController.adicionar();
                case 5 -> disciplinaController.editar();
                case 6 -> disciplinaController.remover();
                case 7 -> disciplinaController.adicionarEstudante();
                case 8 -> disciplinaController.removerEstudante();
                case 9 -> {
                    printer.printLinha();
                    printer.print("Disciplinas e seus estudantes:");
                    disciplinaController.listarTudo();
                    printer.printLinha();
                    printer.print("Estudantes cadastrados:");
                    estudanteService.listar();
                }
                case 10 -> printer.print("Encerrando...");
                default -> printer.print("Opção inválida.");
            }
        } while (opcao != 10);
    }
}