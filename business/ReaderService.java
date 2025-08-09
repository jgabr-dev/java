package business;

import java.util.Scanner;

public class ReaderService {
    Scanner scanner = new Scanner(System.in);

    public int lerInt(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextInt();
    }

    public String lerString(String mensagem) {
        System.out.print(mensagem);
        return scanner.next();
    }
}
