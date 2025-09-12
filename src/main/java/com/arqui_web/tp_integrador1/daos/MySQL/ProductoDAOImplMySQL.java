package com.arqui_web.tp_integrador1.daos.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.arqui_web.tp_integrador1.daos.ProductoDAO;
import com.arqui_web.tp_integrador1.model.Producto;
import com.arqui_web.tp_integrador1.service.ConnectionFactory;

public class ProductoDAOImplMySQL implements ProductoDAO {
	private Connection connection;

	public ProductoDAOImplMySQL() {
		try {
			this.connection = ConnectionFactory.getInstance().connect(ConnectionFactory.MYSQL);
			if (this.connection == null || this.connection.isClosed()) {
				throw new SQLException("No se pudo establecer la conexión.");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void createTable() {
		try {
			if (this.connection.isClosed()) {
				this.connection = ConnectionFactory.getInstance().connect(ConnectionFactory.MYSQL);
			}
			try (Statement st = this.connection.createStatement()) {

				String table = "CREATE TABLE Producto (" + "id INT NOT NULL AUTO_INCREMENT, " + "nombre VARCHAR(45), "
						+ "valor DECIMAL(10,2), " + "PRIMARY KEY (id)" + ") ENGINE=InnoDB";

				st.executeUpdate(table);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void insertProducto(Producto p) {
		try {
			if (this.connection.isClosed()) {
				this.connection = ConnectionFactory.getInstance().connect(ConnectionFactory.MYSQL);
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

	@Override
	public Producto getProductoMayorRecaudacion() {
		try {
			if (this.connection.isClosed()) {
				this.connection = ConnectionFactory.getInstance().connect(ConnectionFactory.MYSQL);
			}
			String sql = "SELECT p.id, p.nombre, p.valor, SUM(fp.cantidad) * p.valor AS recaudacion "
					+ "FROM producto p " + "INNER JOIN facturaproducto fp ON p.id = fp.idProducto " + "GROUP BY p.id "
					+ "ORDER BY recaudacion DESC " + "LIMIT 1";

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
