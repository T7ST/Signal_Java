package com.signal.model;

public class Filme {

    private String codigo;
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
        String codigo,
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
        this.codigo = codigo;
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

    public String getCodigo() {
        return codigo;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    public String getElenco() {
        return elenco;
    }

    public String getPais() {
        return pais;
    }

    public String getDataLancamento() {
        return dataLancamento;
    }

    public String getNota() {
        return nota;
    }

    public String getDuracao() {
        return duracao;
    }

    public String getGenero() {
        return genero;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return "Filme{" +
                "codigo='" + codigo + '\'' +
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
