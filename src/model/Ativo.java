package model;

/**
 * classe abstrata que representa um ativo financeiro qualquer
 * aqui a gente demonstra heranca e encapsulamento
 */
public abstract class Ativo {
    private String ticker;
    private String segmento;
    private String observacoes;
    
    public Ativo(String ticker, String segmento, String observacoes) {
        this.ticker = ticker;
        this.segmento = segmento;
        this.observacoes = observacoes;
    }
    
    // metodo abstrato que vai ser implementado pelas subclasses
    public abstract TipoAtivo getTipo();
    
    // getters e setters para encapsular os atributos
    public String getTicker() {
        return ticker;
    }
    
    public void setTicker(String ticker) {
        this.ticker = ticker;
    }
    
    public String getSegmento() {
        return segmento;
    }
    
    public void setSegmento(String segmento) {
        this.segmento = segmento;
    }
    
    public String getObservacoes() {
        return observacoes;
    }
    
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
    
    @Override
    public String toString() {
        return ticker + " - " + getTipo().getDescricao();
    }
}
