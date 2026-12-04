package com.signal.model;

public class Filme {

    private String id;
    private String categoria;
    private String titulo;
    private String diretor;
    private String elenco;
    private String pais;
    private String dataLancamento;
    private String nota;
    private String duracao;
    private String genero;
    private String descricao;

    public Filme(
        String id,
        String categoria,
        String titulo,
        String diretor,
        String elenco,
        String pais,
        String dataLancamento,
        String nota,
        String duracao,
        String genero,
        String descricao
    ) {
        this.id = id;
        this.categoria = categoria;
        this.titulo = titulo;
        this.diretor = diretor;
        this.elenco = elenco;
        this.pais = pais;
        this.dataLancamento = dataLancamento;
        this.nota = nota;
        this.duracao = duracao;
        this.genero = genero;
        this.descricao = descricao;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public String getElenco() {
        return elenco;
    }

    public void setElenco(String elenco) {
        this.elenco = elenco;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getDataLancamento() {
        return dataLancamento;
    }

    public void setDataLancamento(String dataLancamento) {
        this.dataLancamento = dataLancamento;
    }

    public String getNota() {
        return nota;
    }

    public void setNota(String nota) {
        this.nota = nota;
    }

    public String getDuracao() {
        return duracao;
    }

    public void setDuracao(String duracao) {
        this.duracao = duracao;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return "Filme{" +
                "id='" + id + '\'' +
                ", categoria='" + categoria + '\'' +
                ", titulo='" + titulo + '\'' +
                ", diretor='" + diretor + '\'' +
                ", elenco='" + elenco + '\'' +
                ", pais='" + pais + '\'' +
                ", dataLancamento='" + dataLancamento + '\'' +
                ", nota='" + nota + '\'' +
                ", duracao='" + duracao + '\'' +
                ", genero='" + genero + '\'' +
                ", descricao='" + descricao + '\'' +
                '}';
    }
}
