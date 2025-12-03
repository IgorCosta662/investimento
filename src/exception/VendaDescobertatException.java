package exception;

/**
 * excecao lancada quando o investidor tenta vender mais ativos do que ele realmente tem
 */
public class VendaDescobertatException extends Exception {
    
    public VendaDescobertatException(String mensagem) {
        super(mensagem);
    }
    
    public VendaDescobertatException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
