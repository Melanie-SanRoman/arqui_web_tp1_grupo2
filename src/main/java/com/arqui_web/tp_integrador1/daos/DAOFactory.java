package com.arqui_web.tp_integrador1.daos;

import com.arqui_web.tp_integrador1.daos.Derby.ClienteDAOImplDerby;
import com.arqui_web.tp_integrador1.daos.Derby.FacturaDAOImplDerby;
import com.arqui_web.tp_integrador1.daos.Derby.FacturaProductoDAOImplDerby;
import com.arqui_web.tp_integrador1.daos.Derby.ProductoDAOImplDerby;
import com.arqui_web.tp_integrador1.daos.MySQL.ClienteDAOImplMySQL;
import com.arqui_web.tp_integrador1.daos.MySQL.FacturaDAOImplMySQL;
import com.arqui_web.tp_integrador1.daos.MySQL.FacturaProductoDAOImplMySQL;
import com.arqui_web.tp_integrador1.daos.MySQL.ProductoDAOImplMySQL;
import com.arqui_web.tp_integrador1.service.ConnectionFactory;

/**
 * Fábrica de DAOs que devuelve la implementación correspondiente según el tipo
 * de base de datos configurado.
 * <p>
 * Esta clase sigue el patrón Singleton, por lo que siempre devuelve la misma
 * instancia mediante {@link #getInstance()}.
 * </p>
 * <p>
 * Puede crear DAOs para:
 * <ul>
 * <li>{@link ClienteDAO}</li>
 * <li>{@link FacturaDAO}</li>
 * <li>{@link ProductoDAO}</li>
 * <li>{@link FacturaProductoDAO}</li>
 * </ul>
 * </p>
 * <p>
 * Ejemplo de uso:
 * 
 * <pre>
 * DAOFactory factory = DAOFactory.getInstance();
 * ClienteDAO clienteDAO = factory.getClienteDAO(ConnectionFactory.MYSQL);
 * </pre>
 * </p>
 */
public class DAOFactory {
	private static DAOFactory instance = new DAOFactory();

	private DAOFactory() {
	};

	/**
	 * Devuelve la única instancia de DAOFactory (patrón Singleton).
	 *
	 * @return la instancia única de DAOFactory
	 */
	public static DAOFactory getInstance() {
		return instance;
	}

	/**
	 * Devuelve un ClienteDAO según el tipo de base de datos.
	 *
	 * @param type el tipo de base de datos (por ejemplo,
	 *             {@link ConnectionFactory#MYSQL} o
	 *             {@link ConnectionFactory#DERBY})
	 * @return la implementación correspondiente de ClienteDAO
	 * @throws IllegalArgumentException si el tipo no es válido
	 */
	public ClienteDAO getClienteDAO(String type) {

		if (type.equals(ConnectionFactory.MYSQL)) {
			return new ClienteDAOImplMySQL();
		}
		if (type.equals(ConnectionFactory.DERBY)) {
			return new ClienteDAOImplDerby();
		}

		throw new IllegalArgumentException("Tipo de DAO no válido: " + type);
	}

	/**
	 * Devuelve un FacturaDAO según el tipo de base de datos.
	 *
	 * @param type el tipo de base de datos (por ejemplo,
	 *             {@link ConnectionFactory#MYSQL} o
	 *             {@link ConnectionFactory#DERBY})
	 * @return la implementación correspondiente de ClienteDAO
	 * @throws IllegalArgumentException si el tipo no es válido
	 */
	public FacturaDAO getFacturaDAO(String type) {

		if (type.equals(ConnectionFactory.MYSQL)) {
			return new FacturaDAOImplMySQL();
		}
		if (type.equals(ConnectionFactory.DERBY)) {
			return new FacturaDAOImplDerby();
		}

		throw new IllegalArgumentException("Tipo de DAO no válido: " + type);
	}

	/**
	 * Devuelve un ProductoDAO según el tipo de base de datos.
	 *
	 * @param type el tipo de base de datos (por ejemplo,
	 *             {@link ConnectionFactory#MYSQL} o
	 *             {@link ConnectionFactory#DERBY})
	 * @return la implementación correspondiente de ClienteDAO
	 * @throws IllegalArgumentException si el tipo no es válido
	 */
	public ProductoDAO getProductoDAO(String type) {

		if (type.equals(ConnectionFactory.MYSQL)) {
			return new ProductoDAOImplMySQL();
		}
		if (type.equals(ConnectionFactory.DERBY)) {
			return new ProductoDAOImplDerby();
		}

		throw new IllegalArgumentException("Tipo de DAO no válido: " + type);
	}

	/**
	 * Devuelve un FacturaProductoDAO según el tipo de base de datos.
	 *
	 * @param type el tipo de base de datos (por ejemplo,
	 *             {@link ConnectionFactory#MYSQL} o
	 *             {@link ConnectionFactory#DERBY})
	 * @return la implementación correspondiente de ClienteDAO
	 * @throws IllegalArgumentException si el tipo no es válido
	 */
	public FacturaProductoDAO getFacturaProductoDAO(String type) {

		if (type.equals(ConnectionFactory.MYSQL)) {
			return new FacturaProductoDAOImplMySQL();
		}
		if (type.equals(ConnectionFactory.DERBY)) {
			return new FacturaProductoDAOImplDerby();
		}

		throw new IllegalArgumentException("Tipo de DAO no válido: " + type);
	}
}
