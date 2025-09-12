package com.arqui_web.tp_integrador1.daos;

import com.arqui_web.tp_integrador1.model.FacturaProducto;

/**
 * DAO para la entidad {@link FacturaProducto}.
 * <p>
 * Define las operaciones básicas de acceso a datos relacionadas
 * con clientes, independientemente del motor de base de datos.
 * </p>
 * 
 * @author Melanie, Micaela, Emanuel, Geronimo
 */
public interface FacturaProductoDAO {
	
	/**
     * Crea la tabla de base de datos asociada a la entidad {@link FacturaProducto}.
     */
	public void createTable();

	/**
	 * Inserta una nueva FacturaProducto en la base de datos
	 * 
	 * @param facturaProducto objeto {@link FacturaProducto} a guardar
	 */
	public void insertFacturaProducto(FacturaProducto fp);

	/**
     * Cierra la conexión a la base de datos utilizada por el DAO.
     */
	public void closeConnection();
}
