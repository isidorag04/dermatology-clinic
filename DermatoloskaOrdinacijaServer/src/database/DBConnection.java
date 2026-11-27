/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import configuration.Configuration;

public class DBConnection {

    private static DBConnection instance;
    private Connection connection;

    private DBConnection() throws SQLException {

        String url
                = Configuration.getInstance().getProperty("url");

        String username
                = Configuration.getInstance().getProperty("username");

        String password
                = Configuration.getInstance().getProperty("password");

        connection = DriverManager.getConnection(
                url,
                username,
                password
        );

        connection.setAutoCommit(false);
    }

    public static DBConnection getInstance() throws SQLException {

        if (instance == null
                || instance.getConnection() == null
                || instance.getConnection().isClosed()) {

            instance = new DBConnection();
        }

        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}
