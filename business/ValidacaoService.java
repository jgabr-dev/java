package business;

public class ValidacaoService {
    public boolean textoNaoVazio(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    public boolean numeroPositivo(int numero) {
        return numero > 0;
    }
}