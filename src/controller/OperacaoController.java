package controller;

import exception.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import model.*;

/**
 * controller para gerenciar as operacoes de compra e venda
 * aqui a gente trata as excecoes e valida as regras de negocio
 */
public class OperacaoController {
    
    private final List<Operacao> operacoes;
    
    public OperacaoController() {
        this.operacoes = new ArrayList<>();
    }
    
    /**
     * faz uma operacao de compra
     * valida o saldo e atualiza a carteira do investidor
     */
    public void realizarCompra(Investidor investidor, Ativo ativo, LocalDate data, 
                               int quantidade, double precoUnitario, double taxaCorretagem, 
                               String observacoes) throws DadosInvalidosException, SaldoInsuficienteException {
        
        // validacoes basicas
        validarDadosOperacao(quantidade, precoUnitario);
        
        // calcula quanto vai gastar
        double valorTotal = (quantidade * precoUnitario) + taxaCorretagem;
        
        // ve se tem grana
        if (investidor.getSaldo() < valorTotal) {
            throw new SaldoInsuficienteException(
                String.format("saldo insuficiente! necessario: r$ %.2f, disponivel: r$ %.2f", 
                             valorTotal, investidor.getSaldo())
            );
        }
        
        // tira a grana do saldo
        investidor.debitarSaldo(valorTotal);
        
        // atualiza ou cria a posicao
        Posicao posicao = investidor.buscarPosicao(ativo.getTicker());
        if (posicao == null) {
            // cria uma nova posicao
            posicao = new Posicao(ativo, quantidade, precoUnitario);
            investidor.adicionarPosicao(posicao);
        } else {
            // atualiza a posicao existente com novo preco medio
            posicao.atualizarPrecoMedio(quantidade, precoUnitario);
        }
        
        // registra a operacao no historico
        Operacao operacao = new Operacao(investidor, ativo, TipoOperacao.COMPRA, 
                                         data, quantidade, precoUnitario, 
                                         taxaCorretagem, observacoes);
        operacoes.add(operacao);
    }
    
    /**
     * faz uma operacao de venda
     * valida se tem quantidade suficiente e atualiza a carteira
     */
    public void realizarVenda(Investidor investidor, Ativo ativo, LocalDate data, 
                             int quantidade, double precoUnitario, double taxaCorretagem, 
                             String observacoes) throws DadosInvalidosException, VendaDescobertatException {
        
        // validacoes basicas
        validarDadosOperacao(quantidade, precoUnitario);
        
        // busca a posicao do ativo
        Posicao posicao = investidor.buscarPosicao(ativo.getTicker());
        if (posicao == null || posicao.getQuantidade() < quantidade) {
            int qtdDisponivel = (posicao != null) ? posicao.getQuantidade() : 0;
            throw new VendaDescobertatException(
                String.format("quantidade insuficiente para venda! tentou vender: %d, disponivel: %d", 
                             quantidade, qtdDisponivel)
            );
        }
        
        // calcula o valor que vai receber (venda credita mas tira a taxa)
        double valorTotal = (quantidade * precoUnitario) - taxaCorretagem;
        
        // bota a grana no saldo
        investidor.creditarSaldo(valorTotal);
        
        // diminui a quantidade da posicao
        posicao.reduzirQuantidade(quantidade);
        
        // registra a operacao
        Operacao operacao = new Operacao(investidor, ativo, TipoOperacao.VENDA, 
                                         data, quantidade, precoUnitario, 
                                         taxaCorretagem, observacoes);
        operacoes.add(operacao);
    }
    
    /**
     * valida os dados basicos da operacao
     */
    private void validarDadosOperacao(int quantidade, double precoUnitario) throws DadosInvalidosException {
        if (quantidade <= 0) {
            throw new DadosInvalidosException("quantidade deve ser maior que zero!");
        }
        if (precoUnitario <= 0) {
            throw new DadosInvalidosException("preco unitario deve ser maior que zero!");
        }
    }
    
    /**
     * lista todas as operacoes de um investidor especifico
     */
    public List<Operacao> listarOperacoesPorInvestidor(Investidor investidor) {
        List<Operacao> resultado = new ArrayList<>();
        for (Operacao op : operacoes) {
            if (op.getInvestidor().equals(investidor) && !op.isEstornada()) {
                resultado.add(op);
            }
        }
        return resultado;
    }
    
    public List<Operacao> getOperacoes() {
        return new ArrayList<>(operacoes);
    }
}
