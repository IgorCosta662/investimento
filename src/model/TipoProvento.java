package model;

/**
 * enum para os tipos de provento que podem ser pagos
 */
public enum TipoProvento {
    DIVIDENDO("dividendo"),
    JCP("juros sobre capital proprio"),
    OUTRO("outro");
    
    private final String descricao;
    
    TipoProvento(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
