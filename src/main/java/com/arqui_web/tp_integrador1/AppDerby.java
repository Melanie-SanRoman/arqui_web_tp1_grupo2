package com.arqui_web.tp_integrador1;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.arqui_web.tp_integrador1.daos.ClienteDAO;
import com.arqui_web.tp_integrador1.daos.DAOFactory;
import com.arqui_web.tp_integrador1.daos.FacturaDAO;
import com.arqui_web.tp_integrador1.daos.FacturaProductoDAO;
import com.arqui_web.tp_integrador1.daos.ProductoDAO;
import com.arqui_web.tp_integrador1.model.Producto;
import com.arqui_web.tp_integrador1.service.ConnectionFactory;
import com.arqui_web.tp_integrador1.service.loadersCSV.ClienteLoaderCSV;
import com.arqui_web.tp_integrador1.service.loadersCSV.FacturaLoaderCSV;
import com.arqui_web.tp_integrador1.service.loadersCSV.FacturaProductoLoaderCSV;
import com.arqui_web.tp_integrador1.service.loadersCSV.ProductoLoaderCSV;

/**
 * Punto de entrada de la aplicación JDBC para Derby.
 * <p>
 * Responsabilidades principales:
 * <ul>
 * <li>Inicializar los DAOs mediante la factoría {@link DAOFactory}.</li>
 * <li>Crear las tablas requeridas en la base de datos ({@code Cliente},
 * {@code Factura}, {@code Producto}, {@code FacturaProducto}).</li>
 * <li>Cargar datos iniciales desde archivos CSV, utilizando las clases loader
 * correspondientes.</li>
 * </ul>
 * </p>
 *
 * <p>
 * Requisitos:
 * <ul>
 * <li>La base de datos debe estar accesible y configurada en
 * {@link ConnectionFactory}.</li>
 * <li>Los archivos CSV deben estar disponibles en el directorio
 * {@code src/main/resources} con nombres específicos: {@code clientes.csv},
 * {@code facturas.csv}, {@code productos.csv},
 * {@code facturas-productos.csv}.</li>
 * </ul>
 * </p>
 *
 * <p>
 * Ejecución: <br>
 * Al ejecutarse, la clase muestra en consola mensajes que confirman la creación
 * de tablas y la carga de datos desde los CSV.
 * </p>
 *
 * @author Melanie, Micaela, Geronimo, Emanuel
 * @see DAOFactory
 * @see ConnectionFactory
 * @see ClienteLoaderCSV
 * @see FacturaLoaderCSV
 * @see ProductoLoaderCSV
 * @see FacturaProductoLoaderCSV
 */
public class AppDerby {
	
	/**
	 * Ejecuta consultas sobre productos y clientes, mostrando resultados por
	 * consola.
	 * <p>
	 * Este método realiza las siguientes acciones:
	 * <ul>
	 * <li>Obtiene el producto con mayor recaudación mediante
	 * {@link ProductoDAO#getProductoMayorRecaudacion()} y lo imprime en
	 * consola.</li>
	 * <li>Obtiene un {@link ResultSet} con los clientes ordenados por facturación
	 * mediante {@link ClienteDAO#getClientesOrdenadosPorFacturacion()} y recorre
	 * sus resultados, imprimiendo Id, Nombre y Facturación de cada cliente.</li>
	 * </ul>
	 * </p>
	 * <p>
	 * Cualquier excepción {@link SQLException} generada al recorrer el ResultSet
	 * será capturada y su traza se imprimirá en consola.
	 * </p>
	 *
	 * @throws SQLException si ocurre un error al obtener datos desde la base de
	 *                      datos (capturado internamente).
	 */
	public static void mostrarProductoYClientes(ProductoDAO productoDAO, ClienteDAO clienteDAO) {
		Producto p = productoDAO.getProductoMayorRecaudacion();
		System.out.println(p);

		ResultSet rs = clienteDAO.getClientesOrdenadosPorFacturacion();

		try {
			while (rs.next()) {
				System.out.println(
						"Id: " + rs.getInt(1) + ". Nombre: " + rs.getString(2) + ". Facturacion: " + rs.getDouble(4));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {

		// Obtener una instancia de DAOFactory (patrón Singleton)
		// Asegura que exista un único punto de acceso para todos los DAOs
		DAOFactory daoFactory = DAOFactory.getInstance();

		// Crear los DAOs y las tablas correspondientes
		// La conexión se mantiene como atributo dentro del DAO
		ClienteDAO clienteDAO = daoFactory.getClienteDAO(ConnectionFactory.DERBY);
//	    clienteDAO.createTable(); // Verifica internamente si la conexión está abierta antes de usarla

		FacturaDAO facturaDAO = daoFactory.getFacturaDAO(ConnectionFactory.DERBY);
//	    facturaDAO.createTable(); // Misma lógica: la conexión se gestiona dentro del DAO

		ProductoDAO productoDAO = daoFactory.getProductoDAO(ConnectionFactory.DERBY);
//	    productoDAO.createTable();

		FacturaProductoDAO facturaProductoDAO = daoFactory.getFacturaProductoDAO(ConnectionFactory.DERBY);
//	    facturaProductoDAO.createTable();

		System.out.println("Tablas creadas.");

		// Cargar datos desde CSVs usando los DAOs correspondientes
		// Cada loader recibe el DAO que mantiene su propia conexión como atributo
		ClienteLoaderCSV loaderC = new ClienteLoaderCSV(clienteDAO);
//	    loaderC.loadFromCSV("clientes.csv"); // CSV en src/main/resources

		FacturaLoaderCSV loaderF = new FacturaLoaderCSV(facturaDAO);
//	    loaderF.loadFromCSV("facturas.csv");

		ProductoLoaderCSV loaderP = new ProductoLoaderCSV(productoDAO);
//	    loaderP.loadFromCSV("productos.csv");

		FacturaProductoLoaderCSV loaderFP = new FacturaProductoLoaderCSV(facturaProductoDAO);
//	    loaderFP.loadFromCSV("facturas-productos.csv");

		System.out.println("Productos cargados desde CSV.");

		mostrarProductoYClientes(productoDAO, clienteDAO);
	}
}
