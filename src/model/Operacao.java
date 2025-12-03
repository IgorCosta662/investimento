package model;

import java.time.LocalDate;

/**
 * classe que representa uma operacao de compra ou venda
 * mostra composicao porque operacao tem ativo e investidor
 */
public class Operacao {
    private int id;
    private Investidor investidor;
    private Ativo ativo;
    private TipoOperacao tipo;
    private LocalDate data;
    private int quantidade;
    private double precoUnitario;
    private double taxaCorretagem;
    private String observacoes;
    private boolean estornada; // controla se foi estornada pro historico
    
    public Operacao(Investidor investidor, Ativo ativo, TipoOperacao tipo, 
                   LocalDate data, int quantidade, double precoUnitario, 
                   double taxaCorretagem, String observacoes) {
        this.investidor = investidor;
        this.ativo = ativo;
        this.tipo = tipo;
        this.data = data;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.taxaCorretagem = taxaCorretagem;
        this.observacoes = observacoes;
        this.estornada = false;
    }
    
    /**
     * calcula o valor total da operacao (quantidade vezes preco mais as taxas)
     */
    public double getValorTotal() {
        return (quantidade * precoUnitario) + taxaCorretagem;
    }
    
    /**
     * marca a operacao como estornada
     */
    public void estornar() {
        this.estornada = true;
    }
    
    // getters e setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public Investidor getInvestidor() {
        return investidor;
    }
    
    public void setInvestidor(Investidor investidor) {
        this.investidor = investidor;
    }
    
    public Ativo getAtivo() {
        return ativo;
    }
    
    public void setAtivo(Ativo ativo) {
        this.ativo = ativo;
    }
    
    public TipoOperacao getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoOperacao tipo) {
        this.tipo = tipo;
    }
    
    public LocalDate getData() {
        return data;
    }
    
    public void setData(LocalDate data) {
        this.data = data;
    }
    
    public int getQuantidade() {
        return quantidade;
    }
    
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    
    public double getPrecoUnitario() {
        return precoUnitario;
    }
    
    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }
    
    public double getTaxaCorretagem() {
        return taxaCorretagem;
    }
    
    public void setTaxaCorretagem(double taxaCorretagem) {
        this.taxaCorretagem = taxaCorretagem;
    }
    
    public String getObservacoes() {
        return observacoes;
    }
    
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
    
    public boolean isEstornada() {
        return estornada;
    }
    
    public void setEstornada(boolean estornada) {
        this.estornada = estornada;
    }
}
