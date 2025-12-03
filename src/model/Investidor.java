package model;

import java.util.ArrayList;
import java.util.List;

/**
 * classe que representa um investidor que usa o sistema
 * aqui a gente mostra composicao (investidor tem posicoes) e encapsulamento
 */
public class Investidor {
    private int id;
    private String nome;
    private String cpf;
    private String login;
    private String senha;
    private PerfilUsuario perfil;
    private double saldo; // grana disponivel em caixa
    
    // composicao: investidor tem posicoes
    private final List<Posicao> posicoes;
    
    public Investidor(String nome, String cpf, String login, String senha, PerfilUsuario perfil, double saldoInicial) {
        this.nome = nome;
        this.cpf = cpf;
        this.login = login;
        this.senha = senha;
        this.perfil = perfil;
        this.saldo = saldoInicial;
        this.posicoes = new ArrayList<>();
    }
    
    /**
     * adiciona um aporte ao saldo do investidor
     */
    public void adicionarAporte(double valor) {
        this.saldo += valor;
    }
    
    /**
     * faz uma retirada do saldo se tiver grana suficiente
     */
    public void realizarRetirada(double valor) throws exception.SaldoInsuficienteException {
        if (valor > this.saldo) {
            throw new exception.SaldoInsuficienteException("saldo insuficiente para retirada!");
        }
        this.saldo -= valor;
    }
    
    /**
     * tira dinheiro do saldo (usado nas compras)
     */
    public void debitarSaldo(double valor) {
        this.saldo -= valor;
    }
    
    /**
     * bota dinheiro no saldo (usado nas vendas e proventos)
     */
    public void creditarSaldo(double valor) {
        this.saldo += valor;
    }
    
    /**
     * procura uma posicao pelo ticker do ativo
     */
    public Posicao buscarPosicao(String ticker) {
        for (Posicao posicao : posicoes) {
            if (posicao.getAtivo().getTicker().equalsIgnoreCase(ticker)) {
                return posicao;
            }
        }
        return null;
    }
    
    /**
     * adiciona uma nova posicao na carteira
     */
    public void adicionarPosicao(Posicao posicao) {
        this.posicoes.add(posicao);
    }
    
    // getters e setters para encapsular os dados
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getCpf() {
        return cpf;
    }
    
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
    public String getLogin() {
        return login;
    }
    
    public void setLogin(String login) {
        this.login = login;
    }
    
    public String getSenha() {
        return senha;
    }
    
    public void setSenha(String senha) {
        this.senha = senha;
    }
    
    public PerfilUsuario getPerfil() {
        return perfil;
    }
    
    public void setPerfil(PerfilUsuario perfil) {
        this.perfil = perfil;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    public List<Posicao> getPosicoes() {
        return new ArrayList<>(posicoes); // retorna uma copia pra nao baguncar a lista original
    }
}
