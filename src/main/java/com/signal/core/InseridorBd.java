package com.signal.core;

import com.signal.core.providers.DBConnectionProvider;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class InseridorBd {

    private final JdbcTemplate jdbcTemplate;

    public InseridorBd() {
        DBConnectionProvider dbConnectionProvider = new DBConnectionProvider();
        this.jdbcTemplate = dbConnectionProvider.getConnection();
    }

    protected JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    protected void executarInsert(String sql, Object... params) {
        jdbcTemplate.update(sql, params);
    }

    protected void executarBatch(String sql, List<Object[]> batchArgs) {
        if (batchArgs == null || batchArgs.isEmpty()) {
            return;
        }
        jdbcTemplate.batchUpdate(sql, batchArgs);
    }
}