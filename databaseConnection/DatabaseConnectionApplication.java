package com.ns.databaseConnection;

import com.ns.databaseConnection.container.DatabaseAccess;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DatabaseConnectionApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(DatabaseConnectionApplication.class, args);

		DatabaseAccess databaseAccess = context.getBean(DatabaseAccess.class);

		databaseAccess.fetchData();
	}

}
