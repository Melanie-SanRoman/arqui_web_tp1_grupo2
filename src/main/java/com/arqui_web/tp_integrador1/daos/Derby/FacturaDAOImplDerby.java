package com.arqui_web.tp_integrador1.daos.Derby;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import com.arqui_web.tp_integrador1.daos.FacturaDAO;
import com.arqui_web.tp_integrador1.model.Factura;
import com.arqui_web.tp_integrador1.service.ConnectionFactory;

public class FacturaDAOImplDerby implements FacturaDAO {

	private Connection connection;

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

	@Override
	public void createTable() {
		try {
			if (this.connection.isClosed()) {
				this.connection = ConnectionFactory.getInstance().connect(ConnectionFactory.DERBY);
			}
			try (Statement st = this.connection.createStatement()) {

				String table = "CREATE TABLE Factura (" + "  id INT NOT NULL GENERATED ALWAYS AS IDENTITY, "
						+ "  idCliente INT NOT NULL, " + "  PRIMARY KEY (id), " + "  CONSTRAINT fk_factura_cliente "
						+ "    FOREIGN KEY (idCliente) REFERENCES Cliente(id) "
						+ "    ON UPDATE CASCADE ON DELETE RESTRICT" + ") ENGINE=InnoDB";

				st.executeUpdate(table);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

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
