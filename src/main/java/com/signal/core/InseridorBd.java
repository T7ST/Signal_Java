package com.signal.core;

import com.signal.model.Filme;
import com.signal.model.Log;
import com.signal.core.providers.DBConnectionProvider;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class InseridorBd {

    DBConnectionProvider dbConnectionProvider = new DBConnectionProvider();
    JdbcTemplate connection = dbConnectionProvider.getConnection();

    public void inserirFilmes(List<Filme> registros) {
        if (registros == null || registros.isEmpty()) {
            return;
        }

        String sql = """
                INSERT INTO dados_tratados (
                    id, categoria, titulo, diretor, elenco, pais,
                    data_lancamento, nota, duracao, genero, descricao
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        for (Filme registro : registros) {

            if (registro != null && "Movie".equals(registro.getCategoria())) {
                connection.update(
                        sql,
                        registro.getId(),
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
                );
            }
        }
    }

    public void inserirLogs(List<Log> registros) {
        if (registros == null || registros.isEmpty()) {
            return;
        }

        String sql = """
                INSERT INTO historico_log (
                    nivel, mensagem, origem, dataRegistro
                ) VALUES (?, ?, ?, ?)
                """;

        for (Log registro : registros) {
            
            connection.update(
                    sql,
                    registro.getNivel(),
                    registro.getMensagem(),
                    registro.getOrigem(),
                    registro.getDataRegistro()
            );
        }
    }
}
