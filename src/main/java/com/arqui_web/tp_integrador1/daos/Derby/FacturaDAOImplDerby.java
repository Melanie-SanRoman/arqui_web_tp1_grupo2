package com.arqui_web.tp_integrador1.daos.Derby;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import com.arqui_web.tp_integrador1.daos.FacturaDAO;
import com.arqui_web.tp_integrador1.model.Cliente;
import com.arqui_web.tp_integrador1.model.Factura;
import com.arqui_web.tp_integrador1.service.ConnectionFactory;

/**
 * Implementación de {@link FacturaDAO} para la base de datos Derby.
 * <p>
 * Esta clase proporciona las operaciones básicas de persistencia para la
 * entidad {@link Factura}, gestionando la conexión mediante
 * {@link ConnectionFactory}.
 * </p>
 *
 * <p>
 * Métodos implementados:
 * </p>
 * <ul>
 * <li>Crear la tabla de facturas en la base de datos con
 * {@link #createTable()}.</li>
 * <li>Insertar instancias de {@link Factura} con
 * {@link #insertFactura(Factura)}.</li>
 * <li>Cerrar la conexión con {@link #closeConnection()}.</li>
 * </ul>
 *
 * <p>
 * <b>Nota:</b> En caso de error, los métodos capturan {@link SQLException} e
 * imprimen en consola.
 * </p>
 */
public class FacturaDAOImplDerby implements FacturaDAO {

	private Connection connection;

	/**
	 * Constructor por defecto.
	 * <p>
	 * Intenta establecer una conexión a Derby mediante {@link ConnectionFactory}.
	 * Si no puede, lanza una excepción que es capturada e impresa en consola.
	 * </p>
	 */
	public FacturaDAOImplDerby() {
		try {
			this.connection = ConnectionFactory.getInstance().connect(ConnectionFactory.DERBY);
			if (this.connection == null || this.connection.isClosed()) {
				throw new SQLException("No se pudo establecer la conexión.");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Crea la tabla {@code Factura} en la base de datos Derby.
	 * <p>
	 * La tabla contiene las siguientes columnas:
	 * <ul>
	 * <li>{@code id} (clave primaria, autoincremental).</li>
	 * <li>{@code idCliente} (clave foranea, referencia a la tabla {@link Cliente})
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
				this.connection = ConnectionFactory.getInstance().connect(ConnectionFactory.DERBY);
			}
			try (Statement st = this.connection.createStatement()) {

				String table = "CREATE TABLE Factura (" + "  id INT NOT NULL GENERATED ALWAYS AS IDENTITY, "
						+ "  idCliente INT NOT NULL, " + "  PRIMARY KEY (id), " + "  CONSTRAINT fk_factura_cliente "
						+ "    FOREIGN KEY (idCliente) REFERENCES Cliente(id) " + "    ON DELETE RESTRICT" + ")";

				st.executeUpdate(table);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Inserta una nueva factura en la tabla {@code Factura}.
	 *
	 * @param f el objeto {@link Factura} a insertar
	 *          <p>
	 *          Si la conexión está cerrada, intenta reabrirla automáticamente.
	 *          </p>
	 */
	@Override
	public void insertFactura(Factura f) {
		try {
			if (this.connection.isClosed()) {
				this.connection = ConnectionFactory.getInstance().connect(ConnectionFactory.DERBY);
			}
			String insert = "INSERT INTO Factura(idCliente) VALUES (?)";

			try (PreparedStatement ps = this.connection.prepareStatement(insert)) {

				ps.setInt(1, f.getIdCliente());
				ps.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Cierra la conexión activa a la base de datos Derby, si está abierta.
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
