package com.signal.modules.filmes;

import com.signal.core.InseridorBd;
import com.signal.model.Filme;

import java.util.ArrayList;
import java.util.List;

public class InseridorFilmes extends InseridorBd {

    private static final String SQL_INSERT_FILME = """
            INSERT INTO dados_tratados (
                codigo, categoria, titulo, diretor, elenco, pais,
                dataLancamento, nota, duracao, genero, descricao
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

    public void inserirFilmes(List<Filme> registros) {
        if (registros == null || registros.isEmpty()) {
            return;
        }

        List<Object[]> parametros = new ArrayList<>();

        for (Filme registro : registros) {
            if (registro != null && "Movie".equals(registro.getCategoria())) {
                parametros.add(new Object[]{
                        registro.getCodigo(),
                        registro.getCategoria(),
                        registro.getTitulo(),
                        registro.getDiretor(),
                        registro.getElenco(),
                        registro.getPais(),
                        registro.getDataLancamento(),
                        registro.getNota(),
                        registro.getDuracao(),
                        registro.getGenero(),
                        registro.getDescricao()
                });
            }
        }

        super.executarBatch(SQL_INSERT_FILME, parametros);
    }
}