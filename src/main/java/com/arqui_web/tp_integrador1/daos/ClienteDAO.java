package com.arqui_web.tp_integrador1.daos;

import java.util.List;

import com.arqui_web.tp_integrador1.model.Cliente;

public interface ClienteDAO {

	public void createTable();

	public void insertCliente(Cliente c);

	/*
	 * 
	 */
	public List<Cliente> getClienteMasFacturados();
	
	public void closeConnection();
}
