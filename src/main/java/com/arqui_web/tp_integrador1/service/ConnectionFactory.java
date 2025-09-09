package com.arqui_web.tp_integrador1.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory { 
	public static final String MYSQL = "mysql";
	public static final String DERBY = "derby";

	private static ConnectionFactory instance = new ConnectionFactory();
	private Connection connection;

	private ConnectionFactory() {};

	public static ConnectionFactory getInstance() {
		return instance;
	}

	public Connection connect(String type) {
		if (this.connection != null) {
			this.disconnect();
		}
		if (type.equals(MYSQL)) {
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				this.connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/tpIntegrador1", "root", "");

			} catch (IllegalArgumentException | SecurityException | ClassNotFoundException | SQLException e) {
				e.printStackTrace();
				System.exit(1);
			}
		}

		if (type.equals(DERBY)) {
			try {
				Class.forName("org.apache.derby.jdbc.EmbeddedDriver");
				this.connection = DriverManager.getConnection("jdbc:derby:tpIntegrador1;create=true");

			} catch (IllegalArgumentException | SecurityException | ClassNotFoundException | SQLException e) {
				e.printStackTrace();
				System.exit(1);
			}
		}

		return this.connection;
	}

	public Connection connection() {
		return this.connection;
	}

	public void disconnect() {
		if (connection != null) {
			try {
				connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
}
