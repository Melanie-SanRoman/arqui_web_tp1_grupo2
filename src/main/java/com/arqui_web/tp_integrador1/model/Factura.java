package com.arqui_web.tp_integrador1.model;

public class Factura {
	private int id;
	private int idCliente;
	
	public Factura() {
		super();
	}
	
	public Factura(int id, int idCliente) {
		super();
		this.id = id;
		this.idCliente = idCliente;
	}

	public int getId() {
		return id;
	}

	public int getIdCliente() {
		return idCliente;
	}

	@Override
	public String toString() {
		return "Factura [id=" + id + ", idCliente=" + idCliente + "]";
	} 
}
