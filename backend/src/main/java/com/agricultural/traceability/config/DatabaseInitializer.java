package com.agricultural.traceability.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Component
public class DatabaseInitializer {

    private static final Logger logger = LoggerFactory.getLogger(DatabaseInitializer.class);

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @PostConstruct
    public void init() {
        try {
            if (!checkTablesExist()) {
                logger.info("数据库表不存在，开始初始化...");
                executeSchemaScript();
                logger.info("数据库初始化完成！");
            } else {
                logger.info("数据库表已存在，跳过初始化");
            }
        } catch (Exception e) {
            logger.error("数据库初始化失败: " + e.getMessage(), e);
        }
    }

    private boolean checkTablesExist() {
        try {
            jdbcTemplate.queryForObject("SELECT COUNT(*) FROM farmer", Integer.class);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private void executeSchemaScript() throws Exception {
        ClassPathResource resource = new ClassPathResource("db/schema.sql");
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {
            
            StringBuilder sqlBuilder = new StringBuilder();
            String line;
            List<String> statements = new ArrayList<>();
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("--")) {
                    continue;
                }
                sqlBuilder.append(line).append(" ");
                
                if (line.endsWith(";")) {
                    String sql = sqlBuilder.toString().trim();
                    if (!sql.isEmpty()) {
                        statements.add(sql.substring(0, sql.length() - 1));
                    }
                    sqlBuilder.setLength(0);
                }
            }
            
            if (sqlBuilder.length() > 0) {
                String sql = sqlBuilder.toString().trim();
                if (!sql.isEmpty() && sql.endsWith(";")) {
                    statements.add(sql.substring(0, sql.length() - 1));
                }
            }
            
            for (String statement : statements) {
                if (!statement.isEmpty()) {
                    try {
                        jdbcTemplate.execute(statement);
                        logger.debug("执行SQL成功: " + statement.substring(0, Math.min(50, statement.length())) + "...");
                    } catch (Exception e) {
                        logger.warn("执行SQL失败（可能已存在）: " + e.getMessage());
                    }
                }
            }
            
            logger.info("共执行 " + statements.size() + " 条SQL语句");
        }
    }
}
