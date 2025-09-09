package com.arqui_web.tp_integrador1.daos.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import com.arqui_web.tp_integrador1.daos.FacturaProductoDAO;
import com.arqui_web.tp_integrador1.model.FacturaProducto;
import com.arqui_web.tp_integrador1.service.ConnectionFactory;

public class FacturaProductoDAOImplMySQL implements FacturaProductoDAO {
	private Connection connection;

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
