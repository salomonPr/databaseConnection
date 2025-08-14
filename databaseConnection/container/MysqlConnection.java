package com.ns.databaseConnection.container;

import org.springframework.stereotype.Component;

@Component
public class MysqlConnection implements DatabaseConnection{
    @Override
    public void connect() {
        System.out.println("Connecting to MySQL database...");
    }

    @Override
    public void excuteQuery(String query) {
        System.out.println("Executing query: " + query + " on MySQL database.");

    }

    @Override
    public void disconnect() {
        System.out.println("Disconnecting from MySQL database...");
    }
}
