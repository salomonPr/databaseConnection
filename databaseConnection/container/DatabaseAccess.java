package com.ns.databaseConnection.container;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DatabaseAccess {

    @Autowired
    private final DatabaseConnection connection;


    public DatabaseAccess(DatabaseConnection connection) {
        this.connection = connection;
    }

    public void fetchData(){
        connection.connect();
        connection.excuteQuery("use student ");
        connection.disconnect();
    }
}
