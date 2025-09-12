package com.arqui_web.tp_integrador1.daos;

import com.arqui_web.tp_integrador1.model.Factura;

/**
 * DAO para la entidad {@link Factura}.
 * <p>
 * Define las operaciones básicas de acceso a datos relacionadas
 * con clientes, independientemente del motor de base de datos.
 * </p>
 * 
 * @author Melanie, Micaela, Emanuel, Geronimo
 */
public interface FacturaDAO {

	/**
     * Crea la tabla de base de datos asociada a la entidad {@link Factura}.
     */
	public void createTable();

	/**
	 * Inserta una nueva factura en la base de datos
	 * 
	 * @param factura objeto {@link Factura} a guardar
	 */
	public void insertFactura(Factura f);

	/**
     * Cierra la conexión a la base de datos utilizada por el DAO.
     */
	public void closeConnection();
}
