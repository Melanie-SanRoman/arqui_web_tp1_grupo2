package com.arqui_web.tp_integrador1.daos.Derby;

import java.sql.Connection;
import java.sql.PreparedStatement;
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
						+ "nombre VARCHAR(45), " + "valor DECIMAL(10,2), " + "PRIMARY KEY (id)" + ") ENGINE=InnoDB";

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
