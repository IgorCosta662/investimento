package model;

/**
 * enum para representar os tipos de ativos que podem ser negociados
 */
public enum TipoAtivo {
    ACAO("acao"),
    FII("fundo imobiliario");
    
    private final String descricao;
    
    TipoAtivo(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
