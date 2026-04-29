package com.example.librarymanagement.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

/**
 * Simple startup DB connection test.
 * <p>
 * It does NOT change business logic. It only logs whether the database is reachable.
 * </p>
 */
@Component
public class DatabaseConnectionTester implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DatabaseConnectionTester.class);

    private final JdbcTemplate jdbcTemplate;

    public DatabaseConnectionTester(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(String... args) {
        try {
            Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
            logger.info("DB connection test OK. SELECT 1 = {}", result);
        } catch (Exception ex) {
            // Log the error, but do not stop the application (temporary fix requirement).
            logger.warn("DB connection test FAILED (application may still start): {}", ex.getMessage());
            logger.debug("DB connection test failure stacktrace", ex);
        }
    }
}

