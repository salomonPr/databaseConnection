package com.ns.databaseConnection.container;

public interface DatabaseConnection {

    void connect();
    void excuteQuery(String query);
    void disconnect();

}
