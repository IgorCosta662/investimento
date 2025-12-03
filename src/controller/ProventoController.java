package controller;

import exception.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import model.*;

/**
 * controller para gerenciar os proventos tipo dividendos e jcp
 */
public class ProventoController {
    
    private final List<Provento> proventos;
    
    public ProventoController() {
        this.proventos = new ArrayList<>();
    }
    
    /**
     * cadastra um provento novo e ja credita automatico pra quem tem o ativo
     */
    public void cadastrarProvento(Ativo ativo, TipoProvento tipo, double valorPorCota, 
                                  LocalDate dataPagamento, String observacoes, 
                                  Investidor investidor) throws DadosInvalidosException {
        
        if (valorPorCota <= 0) {
            throw new DadosInvalidosException("valor por cota deve ser maior que zero!");
        }
        
        // cria o provento
        Provento provento = new Provento(ativo, tipo, valorPorCota, dataPagamento, observacoes);
        proventos.add(provento);
        
        // processa o pagamento pro investidor
        processarPagamentoProvento(provento, investidor);
    }
    
    /**
     * processa o pagamento do provento pra um investidor especifico
     */
    private void processarPagamentoProvento(Provento provento, Investidor investidor) {
        Posicao posicao = investidor.buscarPosicao(provento.getAtivo().getTicker());
        
        if (posicao != null && posicao.getQuantidade() > 0) {
            double valorTotal = provento.calcularValorTotal(posicao.getQuantidade());
            investidor.creditarSaldo(valorTotal);
        }
    }
    
    /**
     * lista todos os proventos de um ativo especifico
     */
    public List<Provento> listarProventosPorAtivo(Ativo ativo) {
        List<Provento> resultado = new ArrayList<>();
        for (Provento p : proventos) {
            if (p.getAtivo().getTicker().equals(ativo.getTicker())) {
                resultado.add(p);
            }
        }
        return resultado;
    }
    
    public List<Provento> getProventos() {
        return new ArrayList<>(proventos);
    }
}
