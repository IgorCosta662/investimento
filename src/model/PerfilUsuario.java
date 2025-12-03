package model;

/**
 * enum para os tipos de perfil de usuario do sistema
 */
public enum PerfilUsuario {
    INVESTIDOR("investidor"),
    ADMINISTRADOR("administrador");
    
    private final String descricao;
    
    PerfilUsuario(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
