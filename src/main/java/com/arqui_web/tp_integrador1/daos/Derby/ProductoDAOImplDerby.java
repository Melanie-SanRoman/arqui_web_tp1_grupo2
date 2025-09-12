package com.arqui_web.tp_integrador1.daos.Derby;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.arqui_web.tp_integrador1.daos.ProductoDAO;
import com.arqui_web.tp_integrador1.model.Producto;
import com.arqui_web.tp_integrador1.service.ConnectionFactory;

public class ProductoDAOImplDerby implements ProductoDAO {

	private Connection connection;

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
