package com.arqui_web.tp_integrador1.daos.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import com.arqui_web.tp_integrador1.daos.FacturaProductoDAO;
import com.arqui_web.tp_integrador1.model.FacturaProducto;
import com.arqui_web.tp_integrador1.service.ConnectionFactory;

/**
 * Implementación de {@link FacturaProductoDAO} para la base de datos MySQL.
 * <p>
 * Esta clase proporciona las operaciones básicas de persistencia para la
 * entidad {@link FacturaProducto}, gestionando la conexión mediante
 * {@link ConnectionFactory}.
 * </p>
 *
 * <p>
 * Métodos implementados:
 * </p>
 * <ul>
 * <li>Crear la tabla de relacionada de facturas y productos en la base de datos con
 * {@link #createTable()}.</li>
 * <li>Insertar instancias de {@link FacturaProducto} con
 * {@link #insertFacturaProducto(FacturaProducto)}.</li>
 * <li>Cerrar la conexión con {@link #closeConnection()}.</li>
 * </ul>
 *
 * <p>
 * <b>Nota:</b> En caso de error, los métodos capturan {@link SQLException} e
 * imprimen en consola.
 * </p>
 */
public class FacturaProductoDAOImplMySQL implements FacturaProductoDAO {
	private Connection connection;

	/**
	 * Constructor por defecto.
	 * <p>
	 * Intenta establecer una conexión a MySQL mediante {@link ConnectionFactory}.
	 * Si no puede, lanza una excepción que es capturada e impresa en consola.
	 * </p>
	 */
	public FacturaProductoDAOImplMySQL() {
		try {
			this.connection = ConnectionFactory.getInstance().connect(ConnectionFactory.MYSQL);
			if (this.connection == null || this.connection.isClosed()) {
				throw new SQLException("No se pudo establecer la conexión.");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Crea la tabla {@code FacturaProducto} en la base de datos MySQL.
	 * <p>
	 * La tabla contiene las siguientes columnas:
	 * <ul>
	 * <li>{@code idFactura} (INT).</li>
	 * <li>{@code idProducto} (INT).</li>
	 * <li>{@code cantidad} (INT).</li>
	 * <li>PRIMARY KEY (idFactura, idProducto).</li>
	 * </ul>
	 * </p>
	 * <p>
	 * Si la conexión está cerrada, intenta reabrirla automáticamente.
	 * </p>
	 */
	@Override
	public void createTable() {
		try {
			if (this.connection.isClosed()) {
				this.connection = ConnectionFactory.getInstance().connect(ConnectionFactory.MYSQL);
			}
			try (Statement st = this.connection.createStatement()) {

				String table = "CREATE TABLE FacturaProducto(" + "idFactura INT," + "idProducto INT," + "cantidad INT,"
						+ "PRIMARY KEY(idFactura, idProducto))";
				st.executeUpdate(table);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	/**
	 * Inserta un nuevo producto en la tabla {@code FacturaProducto}.
	 *
	 * @param fp el objeto {@link FacturaProducto} a insertar
	 *          <p>
	 *          Si la conexión está cerrada, intenta reabrirla automáticamente.
	 *          </p>
	 */
	@Override
	public void insertFacturaProducto(FacturaProducto fp) {
		try {
			if (this.connection.isClosed()) {
				this.connection = ConnectionFactory.getInstance().connect(ConnectionFactory.MYSQL);
			}
			String insert = "INSERT INTO FacturaProducto(idFactura, idProducto, cantidad) VALUES (?, ?, ?)";

			try (PreparedStatement ps = this.connection.prepareStatement(insert)) {

				ps.setInt(1, fp.getIdFactura());
				ps.setInt(2, fp.getIdProducto());
				ps.setInt(3, fp.getCantidad());
				ps.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Cierra la conexión activa a la base de datos MySQL, si está abierta.
	 */
	@Override
	public void closeConnection() {
	    try {
	        if (this.connection != null && !this.connection.isClosed()) {
	            this.connection.close();
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
}
