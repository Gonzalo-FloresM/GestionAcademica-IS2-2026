package com.is1.proyecto.config;

import org.javalite.activejdbc.Base;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public final class DBConfigSingleton {

    private static DBConfigSingleton instance;

    private final String dbUrl;
    private final String user;
    private final String pass;
    private final String driver;

    private DBConfigSingleton() {
        this.driver = "org.sqlite.JDBC";
        this.dbUrl = System.getProperty("db.url", "jdbc:sqlite:./db/dev.db");
        this.user = "";
        this.pass = "";
    }

    public static synchronized DBConfigSingleton getInstance() {
        if (instance == null) {
            instance = new DBConfigSingleton();
        }
        return instance;
    }

    public static synchronized void reset() {
        instance = null;
    }

    public void openConnection() {
        Base.open(this.driver, this.dbUrl, this.user, this.pass);
    }

    public void closeConnection() {
        Base.close();
    }

    public void initializeSchema() {
        try {
            openConnection();
            try (InputStream is = getClass().getClassLoader().getResourceAsStream("scheme.sql")) {
                if (is == null) {
                    System.err.println("No se encontró scheme.sql en el classpath");
                    return;
                }
                String schema = new String(is.readAllBytes(), StandardCharsets.UTF_8);
                Base.exec(schema);
            } catch (Exception e) {
                System.err.println("Error al ejecutar el esquema de base de datos: " + e.getMessage());
            }
        } catch (Exception e) {
            System.err.println("Error al conectar para inicializar la base de datos: " + e.getMessage());
        } finally {
            try {
                closeConnection();
            } catch (Exception ignored) {
            }
        }
    }

    public String getDbUrl() {
        return dbUrl;
    }

    public String getUser() {
        return user;
    }

    public String getPass() {
        return pass;
    }

    public String getDriver() {
        return driver;
    }
}

