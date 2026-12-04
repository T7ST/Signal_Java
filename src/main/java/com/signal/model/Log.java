package com.signal.model;

public class Log {

    private String nivel;
    private String mensagem;
    private String origem;
    private String dataRegistro;

    public Log(String nivel, String mensagem, String origem, String dataRegistro) {
        this.nivel = nivel;
        this.mensagem = mensagem;
        this.origem = origem;
        this.dataRegistro = dataRegistro;
    }

    public String getNivel() {
        return nivel;
    }

    public String getMensagem() {
        return mensagem;
    }

    public String getOrigem() {
        return origem;
    }

    public String getDataRegistro() {
        return dataRegistro;
    }
}
