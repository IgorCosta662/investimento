package exception;

/**
 * excecao lancada quando o investidor tenta fazer uma compra mas nao tem grana suficiente
 */
public class SaldoInsuficienteException extends Exception {
    
    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
    
    public SaldoInsuficienteException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
