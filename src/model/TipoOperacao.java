package model;

/**
 * enum para os tipos de operacao que o sistema aceita
 */
public enum TipoOperacao {
    COMPRA("compra"),
    VENDA("venda");
    
    private final String descricao;
    
    TipoOperacao(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
