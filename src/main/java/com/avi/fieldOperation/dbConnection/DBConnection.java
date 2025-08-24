package com.avi.fieldOperation.dbConnection;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.tomcat.dbcp.dbcp2.BasicDataSource;

public class DBConnection implements DBinfo{

    private static BasicDataSource dataSource;

    static {
        try {
            // Setting up the database connection pool
            dataSource = new BasicDataSource();
            dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
            dataSource.setUrl(dburl);
            dataSource.setUsername(user);
            dataSource.setPassword(pword);

            // Optional: Set the maximum number of connections in the pool
            dataSource.setMaxTotal(50);  // max connections
            dataSource.setMaxIdle(30);   // max idle connections
            dataSource.setMinIdle(5);    // min idle connections

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get a connection from the pool
    public static Connection getCon() throws SQLException {
        return dataSource.getConnection();  // Returns a pooled connection
    }
}

