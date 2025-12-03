package model;

/**
 * classe que representa uma acao normal da bolsa
 * herda de ativo para reaproveitar codigo
 */
public class Acao extends Ativo {
    
    public Acao(String ticker, String segmento, String observacoes) {
        super(ticker, segmento, observacoes);
    }
    
    @Override
    public TipoAtivo getTipo() {
        return TipoAtivo.ACAO;
    }
}
