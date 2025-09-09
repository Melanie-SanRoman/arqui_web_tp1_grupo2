package com.arqui_web.tp_integrador1.daos;

import com.arqui_web.tp_integrador1.model.Factura;

public interface FacturaDAO {

	public void createTable();

	public void insertFactura(Factura f);

	public void closeConnection();
}
