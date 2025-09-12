package com.arqui_web.tp_integrador1.daos.Derby;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.arqui_web.tp_integrador1.daos.ClienteDAO;
import com.arqui_web.tp_integrador1.model.Cliente;
import com.arqui_web.tp_integrador1.service.ConnectionFactory;

/**
 * Implementación de {@link ClienteDAO} para la base de datos Derby.
 * <p>
 * Esta clase proporciona las operaciones básicas de persistencia para la
 * entidad {@link Cliente}, gestionando la conexión mediante
 * {@link ConnectionFactory}.
 * </p>
 *
 * <p>
 * Métodos implementados:
 * </p>
 * <ul>
 * <li>Crear la tabla de clientes en la base de datos con
 * {@link #createTable()}.</li>
 * <li>Insertar instancias de {@link Cliente} con
 * {@link #insertCliente(Cliente)}.</li>
 * <li>Obtener un {@link ResultSet} con los clientes ordenados por facturación
 * con {@link #getClientesOrdenadosPorFacturacion()}.</li>
 * <li>Cerrar la conexión con {@link #closeConnection()}.</li>
 * </ul>
 *
 * <p>
 * <b>Nota:</b> En caso de error, los métodos capturan {@link SQLException} e
 * imprimen en consola. El método {@code getClientesOrdenadosPorFacturacion()}
 * retornará {@code null} si ocurre un error.
 * </p>
 */
public class ClienteDAOImplDerby implements ClienteDAO {

	private Connection connection;

	/**
	 * Constructor por defecto.
	 * <p>
	 * Intenta establecer una conexión a Derby mediante {@link ConnectionFactory}.
	 * Si no puede, lanza una excepción que es capturada e impresa en consola.
	 * </p>
	 */
	public ClienteDAOImplDerby() {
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
	 * Crea la tabla {@code Cliente} en la base de datos Derby.
	 * <p>
	 * La tabla contiene las siguientes columnas:
	 * <ul>
	 * <li>{@code id} (clave primaria, autoincremental).</li>
	 * <li>{@code nombre} (VARCHAR 500).</li>
	 * <li>{@code email} (VARCHAR 150).</li>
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
				String table = "CREATE TABLE Cliente(" + "id INT NOT NULL GENERATED ALWAYS AS IDENTITY,"
						+ "nombre VARCHAR(500)," + "email VARCHAR(150)," + "PRIMARY KEY(id))";
				st.executeUpdate(table);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Inserta un nuevo cliente en la tabla {@code Cliente}.
	 *
	 * @param c el objeto {@link Cliente} a insertar
	 * <p>
	 * Si la conexión está cerrada, intenta reabrirla automáticamente.
	 * </p>
	 */
	@Override
	public void insertCliente(Cliente c) {
		try {
			if (this.connection.isClosed()) {
				this.connection = ConnectionFactory.getInstance().connect(ConnectionFactory.DERBY);
			}

			String insert = "INSERT INTO Cliente(nombre, email) VALUES (?, ?)";

			try (PreparedStatement ps = this.connection.prepareStatement(insert)) {

				ps.setString(1, c.getNombre());
				ps.setString(2, c.getEmail());
				ps.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Devuelve un {@link ResultSet} con los clientes ordenados por facturación
	 * total.
	 * <p>
	 * La facturación se calcula multiplicando la cantidad de productos de cada
	 * factura por su valor.
	 *
	 * @return un {@link ResultSet} con las columnas:
	 *         <ul>
	 *         <li>{@code id} del cliente</li>
	 *         <li>{@code nombre}</li>
	 *         <li>{@code email}</li>
	 *         <li>{@code facturacion} (suma total de facturación)</li>
	 *         </ul>
	 *         o {@code null} si ocurre un error.
	 */
	@Override
	public ResultSet getClientesOrdenadosPorFacturacion() {
		try {
			if (this.connection.isClosed()) {
				this.connection = ConnectionFactory.getInstance().connect(ConnectionFactory.DERBY);
			}
			String sql = "SELECT c.id, c.nombre, c.email, SUM(fp.cantidad * p.valor) AS facturacion "
					+ "FROM cliente c " + "INNER JOIN factura f ON c.id = f.idCliente "
					+ "INNER JOIN facturaproducto fp ON f.id = fp.idFactura "
					+ "INNER JOIN producto p ON fp.idProducto = p.id " + "GROUP BY c.id, c.nombre, c.email "
					+ "ORDER BY facturacion DESC";

			PreparedStatement ps = this.connection.prepareStatement(sql);
			return ps.executeQuery();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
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
