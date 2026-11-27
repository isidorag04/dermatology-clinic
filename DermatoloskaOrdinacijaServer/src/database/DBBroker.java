/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;
import model.Odo;

/**
 * Klasa zadužena za izvršavanje SQL naredbi nad bazom podataka.
 *
 * @author igpia
 */
public class DBBroker {

    private final Connection connection;

    public DBBroker() throws Exception {
        connection = DBConnection.getInstance().getConnection();
    }

    public List<Odo> getAll(Odo odo) throws Exception {
        String query = "SELECT * FROM "
                + odo.getTableName()
                + " "
                + odo.getWhere();

        System.out.println(query);

        try (PreparedStatement statement = connection.prepareStatement(query); ResultSet rs = statement.executeQuery()) {
            return odo.getList(rs);
        }
    }

    public List<Odo> getAllJoin(Odo odo) throws Exception {
        String query = "SELECT * FROM "
                + odo.getTableName()
                + odo.join()
                + " "
                + odo.getWhere();

        System.out.println(query);

        try (Statement statement = connection.createStatement(); ResultSet rs = statement.executeQuery(query)) {
            return odo.getList(rs);
        }
    }

    public int add(Odo odo) throws Exception {
        String query = "INSERT INTO "
                + odo.getTableName()
                + " ("
                + odo.getColumnForInsert()
                + ") VALUES ("
                + odo.getValueForInsert()
                + ")";

        System.out.println(query);

        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(query, Statement.RETURN_GENERATED_KEYS);

            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return 0;
    }

    public boolean edit(Odo odo) throws Exception {
        String query = "UPDATE "
                + odo.getTableName()
                + " SET "
                + odo.getValueForUpdate()
                + " WHERE "
                + odo.getGeneretedKey();

        System.out.println(query);

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            return statement.executeUpdate() > 0;
        }
    }

    public boolean delete(Odo odo) throws Exception {
        String query = "DELETE FROM "
                + odo.getTableName()
                + " WHERE "
                + odo.getGeneretedKey();

        System.out.println(query);

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            return statement.executeUpdate() > 0;
        }
    }

    public Odo getObject(Odo odo) throws Exception {
        String query = "SELECT * FROM "
                + odo.getTableName()
                + odo.join()
                + " WHERE "
                + odo.getWhereRb();

        System.out.println(query);

        try (Statement statement = connection.createStatement(); 
                ResultSet rs = statement.executeQuery(query)) {
            return odo.getObject(rs);
        }
    }

    public void commit() throws Exception {
        connection.commit();
        System.out.println("Commit");
    }

    public void rollback() throws Exception {
        connection.rollback();
        System.out.println("Rollback");
    }
}
