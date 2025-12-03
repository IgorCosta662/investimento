package model;

/**
 * classe que representa a posicao de um ativo na carteira
 * mostra composicao porque posicao tem um ativo dentro
 */
public class Posicao {
    private Ativo ativo;
    private int quantidade;
    private double precoMedio;
    
    public Posicao(Ativo ativo, int quantidade, double precoMedio) {
        this.ativo = ativo;
        this.quantidade = quantidade;
        this.precoMedio = precoMedio;
    }
    
    /**
     * atualiza o preco medio quando compra mais ativos
     */
    public void atualizarPrecoMedio(int novaQuantidade, double novoPreco) {
        double valorTotal = (this.quantidade * this.precoMedio) + (novaQuantidade * novoPreco);
        this.quantidade += novaQuantidade;
        this.precoMedio = valorTotal / this.quantidade;
    }
    
    /**
     * diminui a quantidade quando vende (mas nao mexe no preco medio)
     */
    public void reduzirQuantidade(int quantidadeVendida) {
        this.quantidade -= quantidadeVendida;
    }
    
    /**
     * calcula quanto ta investido na posicao total
     */
    public double getValorInvestido() {
        return quantidade * precoMedio;
    }
    
    // getters e setters
    public Ativo getAtivo() {
        return ativo;
    }
    
    public void setAtivo(Ativo ativo) {
        this.ativo = ativo;
    }
    
    public int getQuantidade() {
        return quantidade;
    }
    
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    
    public double getPrecoMedio() {
        return precoMedio;
    }
    
    public void setPrecoMedio(double precoMedio) {
        this.precoMedio = precoMedio;
    }
}
