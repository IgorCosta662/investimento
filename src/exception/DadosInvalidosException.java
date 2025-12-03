package exception;

/**
 * excecao lancada quando os dados informados estao invalidos (valores negativos, campos vazios, etc)
 */
public class DadosInvalidosException extends Exception {
    
    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
    
    public DadosInvalidosException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
