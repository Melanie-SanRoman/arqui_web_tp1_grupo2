package com.arqui_web.tp_integrador1.daos.Derby;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.arqui_web.tp_integrador1.daos.ProductoDAO;
import com.arqui_web.tp_integrador1.model.Producto;
import com.arqui_web.tp_integrador1.service.ConnectionFactory;

/**
 * Implementación de {@link ProductoDAO} para la base de datos DErby.
 * <p>
 * Esta clase proporciona las operaciones básicas de persistencia para la
 * entidad {@link Producto}, gestionando la conexión mediante
 * {@link ConnectionFactory}.
 * </p>
 *
 * <p>
 * Métodos implementados:
 * </p>
 * <ul>
 * <li>Crear la tabla de productos en la base de datos con
 * {@link #createTable()}.</li>
 * <li>Insertar instancias de {@link Producto} con
 * {@link #insertPRoducto(Producto)}.</li>
 * <li>Obtener el {@link Producto} con mayor recaudacion con
 * {@link #getProductoMayorRecaudacion()}.</li>
 * <li>Cerrar la conexión con {@link #closeConnection()}.</li>
 * </ul>
 *
 * <p>
 * <b>Nota:</b> En caso de error, los métodos capturan {@link SQLException} e
 * imprimen en consola. El método {@code getProductoMayorRecaudacion()}
 * retornará {@code null} si ocurre un error.
 * </p>
 */
public class ProductoDAOImplDerby implements ProductoDAO {

	private Connection connection;

	/**
	 * Constructor por defecto.
	 * <p>
	 * Intenta establecer una conexión a Derby mediante {@link ConnectionFactory}.
	 * Si no puede, lanza una excepción que es capturada e impresa en consola.
	 * </p>
	 */
	public ProductoDAOImplDerby() {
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
	 * Crea la tabla {@code Producto} en la base de datos Derby.
	 * <p>
	 * La tabla contiene las siguientes columnas:
	 * <ul>
	 * <li>{@code id} (clave primaria, autoincremental).</li>
	 * <li>{@code nombre} (VARCHAR 45).</li>
	 * <li>{@code valor} (DECIMAL 10,2).</li>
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

				String table = "CREATE TABLE Producto (" + "id INT NOT NULL GENERATED ALWAYS AS IDENTITY, "
						+ "nombre VARCHAR(45), " + "valor DECIMAL(10,2), " + "PRIMARY KEY (id)" + ")";

				st.executeUpdate(table);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Inserta un nuevo producto en la tabla {@code Producto}.
	 *
	 * @param p el objeto {@link Producto} a insertar
	 *          <p>
	 *          Si la conexión está cerrada, intenta reabrirla automáticamente.
	 *          </p>
	 */
	@Override
	public void insertProducto(Producto p) {
		try {
			if (this.connection.isClosed()) {
				this.connection = ConnectionFactory.getInstance().connect(ConnectionFactory.DERBY);
			}
			String insert = "INSERT INTO Producto(nombre, valor) VALUES (?, ?)";

			try (PreparedStatement ps = this.connection.prepareStatement(insert)) {

				ps.setString(1, p.getNombre());
				ps.setFloat(2, p.getValor());
				ps.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Devuelve el {@link Producto} que tenga la mayor recaudacion
	 * <p>
	 * Se define “recaudación” como cantidad de productos vendidos multiplicado por
	 * su valor
	 *
	 * @return un {@link Producto} con las columnas:
	 *         <ul>
	 *         <li>{@code id}</li>
	 *         <li>{@code nombre}</li>
	 *         <li>{@code valor}</li>
	 *         <li>{@code recaudacion} (suma total de las cantidades multiplicado
	 *         por su valor)</li>
	 *         </ul>
	 *         o {@code null} si ocurre un error.
	 */
	@Override
	public Producto getProductoMayorRecaudacion() {
		try {
			if (this.connection.isClosed()) {
				this.connection = ConnectionFactory.getInstance().connect(ConnectionFactory.DERBY);
			}
			String sql = "SELECT p.id, p.nombre, p.valor, SUM(fp.cantidad) * p.valor AS recaudacion "
					+ "FROM producto p " + "INNER JOIN facturaproducto fp ON p.id = fp.idProducto "
					+ "GROUP BY p.id, p.nombre, p.valor " + "ORDER BY recaudacion DESC " + "FETCH FIRST 1 ROWS ONLY";

			try (PreparedStatement ps = this.connection.prepareStatement(sql)) {

				ResultSet rs = ps.executeQuery();

				if (rs.next()) {
					int id = rs.getInt(1);
					String nombre = rs.getString(2);
					float valor = rs.getFloat(3);

					return new Producto(id, nombre, valor);
				}
			}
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
