package com.demo.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class DBUtil {
    private static final String JNDI_NAME = "DS_x";
    private static DataSource dataSource;
    private static final Logger logger = Logger.getLogger(DBUtil.class.getName());

    static {
        try {
            Context ctx = new InitialContext();
            String[] jndiNames = {
                    "java:comp/env/DS_x",
                    "DS_x",
                    "java:/DS_x",
                    "jdbc/DS_x"
            };

            for (String jndiName : jndiNames) {
                try {
                    dataSource = (DataSource) ctx.lookup(jndiName);
                    logger.info("Found DataSource using: " + jndiName);

                    try (Connection conn = dataSource.getConnection()) {
                        logger.info("Test connection successful");
                    }
                    break;  // 使用 break 代替 return

                } catch (NamingException e) {
                    logger.warning("Lookup failed for: " + jndiName);
                }
            }

            if (dataSource == null) {
                throw new NamingException("All JNDI lookups failed");
            }

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Initialization failed", e);
            throw new ExceptionInInitializerError(e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();  // 方法内的正确return
    }

    public static String getNameFromDatabase() {
        String sql = "SELECT name FROM t2 WHERE id = 3";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                String name = rs.getString("name");
                System.out.println("[INFO] Retrieved name from database: " + name);
                return name;
            }

        } catch (SQLException e) {
            System.err.println("[ERROR] Database query failed: " + e.getMessage());
            e.printStackTrace();
        }

        return "No name found";
    }
}