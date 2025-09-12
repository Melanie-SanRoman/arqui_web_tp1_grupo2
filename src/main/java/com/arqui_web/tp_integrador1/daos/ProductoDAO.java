package com.arqui_web.tp_integrador1.daos;

import com.arqui_web.tp_integrador1.model.Producto;

/**
 * DAO para la entidad {@link Poducto}.
 * <p>
 * Define las operaciones básicas de acceso a datos relacionadas con productos,
 * independientemente del motor de base de datos.
 * </p>
 * 
 * @author Melanie, Micaela, Emanuel, Geronimo
 */

public interface ProductoDAO {

	/**
	 * Crea la tabla de base de datos relacionada a la entidad
	 */
	public void createTable();

	/**
	 * Inserta un nuevo producto en la base de datos
	 * 
	 * @param producto objeto {@link Producto} a guardar
	 */
	public void insertProducto(Producto p);

	/**
	 * Devuelve el producto que mas recaudo, se define “recaudación” como cantidad
	 * de productos vendidos multiplicado por su valor.
	 * 
	 * @return producto que mas recaudo
	 */
	public Producto getProductoMayorRecaudacion();

	/**
	 * Cierra la conexión a la base de datos utilizada por el DAO.
	 */
	public void closeConnection();
}
