package com.arqui_web.tp_integrador1.daos.Derby;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.arqui_web.tp_integrador1.daos.ClienteDAO;
import com.arqui_web.tp_integrador1.model.Cliente;
import com.arqui_web.tp_integrador1.service.ConnectionFactory;

public class ClienteDAOImplDerby implements ClienteDAO {

	private Connection connection;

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
