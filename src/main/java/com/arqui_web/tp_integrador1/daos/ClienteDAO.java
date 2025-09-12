package com.arqui_web.tp_integrador1.daos;

import java.sql.ResultSet;

import com.arqui_web.tp_integrador1.model.Cliente;

/**
 * DAO para la entidad {@link Cliente}.
 * <p>
 * Define las operaciones básicas de acceso a datos relacionadas
 * con clientes, independientemente del motor de base de datos.
 * </p>
 * 
 * @author Melanie, Micaela, Emanuel, Geronimo
 */
public interface ClienteDAO {

	/**
     * Crea la tabla de base de datos asociada a la entidad {@link Cliente}.
     */
	public void createTable();
	
	/**
	 * Inserta un nuevo cliente en la base de datos
	 * 
	 * @param cliente objeto {@link Cliente} a guardar
	 */
	public void insertCliente(Cliente c);

	/**
     * Obtiene un ResultSet de clientes ordenados por facturación total,
     * de mayor a menor.
     *
     * @return ResultSet de clientes ordenada por facturación (puede estar vacía si no hay datos)
     */
	public ResultSet getClientesOrdenadosPorFacturacion();
	
	/**
     * Cierra la conexión a la base de datos utilizada por el DAO.
     */
	public void closeConnection();
}
