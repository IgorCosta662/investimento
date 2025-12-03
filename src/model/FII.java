package model;

/**
 * classe que representa um fundo imobiliario (fii)
 * tambem herda de ativo
 */
public class FII extends Ativo {
    
    public FII(String ticker, String segmento, String observacoes) {
        super(ticker, segmento, observacoes);
    }
    
    @Override
    public TipoAtivo getTipo() {
        return TipoAtivo.FII;
    }
}
