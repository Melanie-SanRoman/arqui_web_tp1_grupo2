package com.arqui_web.tp_integrador1.daos;

import com.arqui_web.tp_integrador1.model.FacturaProducto;

public interface FacturaProductoDAO {
	
	public void createTable();

	public void insertFacturaProducto(FacturaProducto fp);

	public void closeConnection();
}
