package com.arqui_web.tp_integrador1.model;

public class FacturaProducto {
	private int idFactura;
    private int idProducto;
    private int cantidad;
    
	public FacturaProducto() {
		super();
	}
	
	public FacturaProducto(int idFactura, int idProducto, int cantidad) {
		super();
		this.idFactura = idFactura;
		this.idProducto = idProducto;
		this.cantidad = cantidad;
	}
	public int getIdFactura() {
		return idFactura;
	}
	public int getIdProducto() {
		return idProducto;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
}
