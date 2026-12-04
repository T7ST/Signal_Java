package com.signal.core.providers;

import org.apache.commons.dbcp2.BasicDataSource;
import org.springframework.jdbc.core.JdbcTemplate;

public class DBConnectionProvider {

    private final BasicDataSource dataSource;

    public DBConnectionProvider() {
        this.dataSource = new BasicDataSource();
        this.dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        this.dataSource.setUrl(System.getenv("DB_URL"));
        this.dataSource.setUsername(System.getenv("DB_USER"));
        this.dataSource.setPassword(System.getenv("DB_PASSWORD"));
    }

    public JdbcTemplate getConnection() {
        return new JdbcTemplate(dataSource);
    }
}