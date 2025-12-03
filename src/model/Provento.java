package model;

import java.time.LocalDate;

/**
 * classe que representa um evento de provento tipo dividendos ou jcp
 * tambem mostra composicao porque provento tem um ativo
 */
public class Provento {
    private int id;
    private Ativo ativo;
    private TipoProvento tipo;
    private double valorPorCota;
    private LocalDate dataPagamento;
    private String observacoes;
    
    public Provento(Ativo ativo, TipoProvento tipo, double valorPorCota, 
                   LocalDate dataPagamento, String observacoes) {
        this.ativo = ativo;
        this.tipo = tipo;
        this.valorPorCota = valorPorCota;
        this.dataPagamento = dataPagamento;
        this.observacoes = observacoes;
    }
    
    /**
     * calcula o valor total do provento baseado na quantidade que voce tem
     */
    public double calcularValorTotal(int quantidadeDetida) {
        return valorPorCota * quantidadeDetida;
    }
    
    // getters e setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public Ativo getAtivo() {
        return ativo;
    }
    
    public void setAtivo(Ativo ativo) {
        this.ativo = ativo;
    }
    
    public TipoProvento getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoProvento tipo) {
        this.tipo = tipo;
    }
    
    public double getValorPorCota() {
        return valorPorCota;
    }
    
    public void setValorPorCota(double valorPorCota) {
        this.valorPorCota = valorPorCota;
    }
    
    public LocalDate getDataPagamento() {
        return dataPagamento;
    }
    
    public void setDataPagamento(LocalDate dataPagamento) {
        this.dataPagamento = dataPagamento;
    }
    
    public String getObservacoes() {
        return observacoes;
    }
    
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}
