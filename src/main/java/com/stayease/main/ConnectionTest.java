package com.stayease.main;

import com.stayease.config.DatabaseConfig;

import java.sql.Connection;

public class ConnectionTest {

    public static void main(String[] args) {

        Connection connection =
                DatabaseConfig.getConnection();

        if (connection != null) {

            System.out.println(
                    "Database Connected Successfully"
            );
        }
    }
}