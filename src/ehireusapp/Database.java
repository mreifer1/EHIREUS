/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ehireusapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author nscardi1
 */
public class Database {
    
    // Based on MySQL_ApacheNetBeans_v2.docx code
    public static final String getJdbcUrl(String databaseName) {
        return "jdbc:mysql://triton.towson.edu:3360/?serverTimezone=EST#/"
                + databaseName
                + "db";
    }
          
    // Based on MySQL_ApacheNetBeans_v2.docx code
    public static final ResultSet executeSQLQuery(
            String databaseName,
            String databasePassword,
            String sqlStatement
    ) throws SQLException {
        Connection connection = DriverManager
                .getConnection(
                        getJdbcUrl(databaseName), 
                        databaseName,
                        databasePassword
                        );

        Statement statement = connection.createStatement();

        return statement.executeQuery(sqlStatement);

    }
    
    // Based on MySQL_ApacheNetBeans_v2.docx code
    public static final int executeSQLUpdate(
            String databaseName,
            String databasePassword,
            String sqlStatement
    ) throws SQLException {
        Connection connection = DriverManager
                .getConnection(
                        getJdbcUrl(databaseName), 
                        databaseName,
                        databasePassword
                        );

        Statement statement = connection.createStatement();

        return statement.executeUpdate(sqlStatement);

    }
    
    // Based on MySQL_ApacheNetBeans_v2.docx code
    // ID returning based on:
    // https://dev.mysql.com/doc/refman/8.4/en/information-functions.html#function_last-insert-id
    public static final long executeSQLUpdateReturnId(
            String databaseName,
            String databasePassword,
            String sqlStatement,
            String idName
    ) throws SQLException {
        Connection connection = DriverManager
                .getConnection(
                        getJdbcUrl(databaseName), 
                        databaseName,
                        databasePassword
                        );

        Statement statement = connection.createStatement();
        statement.executeUpdate(sqlStatement);
        
        ResultSet idResults = statement.executeQuery(SQL.GET_LAST_INSERT_ID);
        idResults.next();
        
        return idResults.getLong(1);
    }
    
}
