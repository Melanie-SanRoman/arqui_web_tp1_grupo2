package com.arqui_web.tp_integrador1.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Factory de conexiones a la base de datos.
 * <p>
 * Implementa el patrón Singleton, asegurando que solo exista una única
 * instancia de {@code ConnectionFactory} durante la ejecución del programa.
 * Permite establecer, obtener y cerrar conexiones hacia distintas bases de
 * datos soportadas (actualmente MySQL y Derby).
 * </p>
 */
public class ConnectionFactory {
	/** Constante que identifica una conexión a MySQL. */
	public static final String MYSQL = "mysql";

	/** Constante que identifica una conexión a Derby. */
	public static final String DERBY = "derby";

	/** Instancia única de la clase (Singleton). */
	private static ConnectionFactory instance = new ConnectionFactory();

	/** Conexión activa a la base de datos. */
	private Connection connection;

	/**
	 * Constructor privado para evitar instanciación externa.
	 */
	private ConnectionFactory() {
	};

	/**
	 * Devuelve la única instancia de {@code ConnectionFactory}.
	 *
	 * @return instancia única de {@code ConnectionFactory}.
	 */
	public static ConnectionFactory getInstance() {
		return instance;
	}

	/**
	 * Establece una conexión con la base de datos indicada.
	 * <p>
	 * Si ya existía una conexión previa, se desconecta antes de crear la nueva.
	 * </p>
	 *
	 * @param type tipo de base de datos a la que conectarse (acepta {@link #MYSQL}
	 *             o {@link #DERBY}).
	 * @return conexión establecida con la base de datos, o {@code null} si ocurre
	 *         un error.
	 * @throws IllegalArgumentException si el tipo de conexión no es válido.
	 */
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

	/**
	 * Obtiene la conexión activa.
	 *
	 * @return conexión actualmente establecida, o {@code null} si no existe.
	 */
	public Connection connection() {
		return this.connection;
	}

	/**
	 * Cierra la conexión activa a la base de datos, si existe.
	 */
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
