package com.arqui_web.tp_integrador1.daos;

import com.arqui_web.tp_integrador1.model.Producto;

public interface ProductoDAO {
	
	public void createTable();

	public void insertProducto(Producto p);

	public void closeConnection();
}
