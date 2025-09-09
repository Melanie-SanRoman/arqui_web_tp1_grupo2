package com.arqui_web.tp_integrador1;

import com.arqui_web.tp_integrador1.daos.ClienteDAO;
import com.arqui_web.tp_integrador1.daos.DAOFactory;
import com.arqui_web.tp_integrador1.daos.FacturaDAO;
import com.arqui_web.tp_integrador1.daos.FacturaProductoDAO;
import com.arqui_web.tp_integrador1.daos.ProductoDAO;
import com.arqui_web.tp_integrador1.service.ConnectionFactory;
import com.arqui_web.tp_integrador1.service.loadersCSV.ClienteLoaderCSV;
import com.arqui_web.tp_integrador1.service.loadersCSV.FacturaLoaderCSV;
import com.arqui_web.tp_integrador1.service.loadersCSV.FacturaProductoLoaderCSV;
import com.arqui_web.tp_integrador1.service.loadersCSV.ProductoLoaderCSV;

public class AppMySQL {
	public static void main(String[] args) {

	    // Obtener una instancia de DAOFactory (patrón Singleton)
	    // Asegura que exista un único punto de acceso para todos los DAOs
	    DAOFactory daoFactory = DAOFactory.getInstance();

	    // Crear un ClienteDAO para MySQL y crear la tabla "Cliente"
	    // La conexión se mantiene como atributo dentro del DAO
	    ClienteDAO clienteDAO = daoFactory.getClienteDAO(ConnectionFactory.MYSQL);
	    clienteDAO.createTable(); // Verifica internamente si la conexión está abierta antes de usarla

	    // Crear un FacturaDAO para MySQL y crear la tabla "Factura"
	    FacturaDAO facturaDAO = daoFactory.getFacturaDAO(ConnectionFactory.MYSQL);
	    facturaDAO.createTable(); // Misma lógica: la conexión se gestiona dentro del DAO

	    // Crear un ProductoDAO para MySQL y crear la tabla "Producto"
	    ProductoDAO productoDAO = daoFactory.getProductoDAO(ConnectionFactory.MYSQL);
	    productoDAO.createTable();

	    // Crear un FacturaProductoDAO para MySQL y crear la tabla "FacturaProducto"
	    FacturaProductoDAO facturaProductoDAO = daoFactory.getFacturaProductoDAO(ConnectionFactory.MYSQL);
	    facturaProductoDAO.createTable();

	    System.out.println("Tablas creadas.");

	    // Cargar datos desde CSVs usando los DAOs correspondientes
	    // Cada loader recibe el DAO que mantiene su propia conexión como atributo
	    ClienteLoaderCSV loaderC = new ClienteLoaderCSV(clienteDAO);
	    loaderC.loadFromCSV("clientes.csv"); // CSV en src/main/resources

	    FacturaLoaderCSV loaderF = new FacturaLoaderCSV(facturaDAO);
	    loaderF.loadFromCSV("facturas.csv");

	    ProductoLoaderCSV loaderP = new ProductoLoaderCSV(productoDAO);
	    loaderP.loadFromCSV("productos.csv");

	    FacturaProductoLoaderCSV loaderFP = new FacturaProductoLoaderCSV(facturaProductoDAO);
	    loaderFP.loadFromCSV("facturas-productos.csv");

	    System.out.println("Productos cargados desde CSV.");
	}
}
