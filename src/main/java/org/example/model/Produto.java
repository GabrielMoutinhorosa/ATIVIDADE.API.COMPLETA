package org.example.model;

public class Produto {

    private Long codigo;
    private String nome;
    private String descricao;
    private String preco;
    private String qntest;

    public Produto(){
    }
    public Produto(Long codigo, String nome, String descricao, String preco, String qntest){
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.descricao = descricao;
        this.qntest = qntest;
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getPreco() {return preco; }

    public void setPreco(String preco) {
        this.preco = preco;
    }

    public String getQntest() {
        return qntest;
    }

    public void setQntest(String qntest) {
        this.qntest = qntest;
    }
}
