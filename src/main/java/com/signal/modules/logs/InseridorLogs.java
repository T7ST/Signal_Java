package com.signal.modules.logs;

import com.signal.core.InseridorBd;
import com.signal.model.Log;

public class InseridorLogs extends InseridorBd {

    private static final String SQL_INSERT_LOG = """
            INSERT INTO historico_log (
                nivel, mensagem, origem, dataRegistro
            ) VALUES (?, ?, ?, ?)
            """;

    public void inserirLog(Log log) {
        if (log == null) {
            return;
        }

        super.executarInsert(
                SQL_INSERT_LOG,
                log.getNivel(),
                log.getMensagem(),
                log.getOrigem(),
                log.getDataRegistro()
        );
    }
}