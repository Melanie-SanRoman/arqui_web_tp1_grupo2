package com.arqui_web.tp_integrador1.daos;

import com.arqui_web.tp_integrador1.daos.MySQL.ClienteDAOImplMySQL;
import com.arqui_web.tp_integrador1.daos.MySQL.FacturaDAOImplMySQL;
import com.arqui_web.tp_integrador1.daos.MySQL.FacturaProductoDAOImplMySQL;
import com.arqui_web.tp_integrador1.daos.MySQL.ProductoDAOImplMySQL;
import com.arqui_web.tp_integrador1.service.ConnectionFactory;

public class DAOFactory {
	private static DAOFactory instance = new DAOFactory();

	private DAOFactory() {
	};

	public static DAOFactory getInstance() {
		return instance;
	}

	public ClienteDAO getClienteDAO(String type) {

		if (type.equals(ConnectionFactory.MYSQL)) {
			return new ClienteDAOImplMySQL();
		}
		if (type.equals(ConnectionFactory.DERBY)) {
//			return new ClienteDAOImplDerby();
		}

		throw new IllegalArgumentException("Tipo de DAO no válido: " + type);
	}

	public FacturaDAO getFacturaDAO(String type) {

		if (type.equals(ConnectionFactory.MYSQL)) {
			return new FacturaDAOImplMySQL();
		}
		if (type.equals(ConnectionFactory.DERBY)) {
//			return new PersonDAOImplDerby();
		}

		throw new IllegalArgumentException("Tipo de DAO no válido: " + type);
	}

	public ProductoDAO getProductoDAO(String type) {

		if (type.equals(ConnectionFactory.MYSQL)) {
			return new ProductoDAOImplMySQL();
		}
		if (type.equals(ConnectionFactory.DERBY)) {
//			return new PersonDAOImplDerby();
		}

		throw new IllegalArgumentException("Tipo de DAO no válido: " + type);
	}

	public FacturaProductoDAO getFacturaProductoDAO(String type) {

		if (type.equals(ConnectionFactory.MYSQL)) {
			return new FacturaProductoDAOImplMySQL();
		}
		if (type.equals(ConnectionFactory.DERBY)) {
//			return new PersonDAOImplDerby();
		}

		throw new IllegalArgumentException("Tipo de DAO no válido: " + type);
	}
}
