package com.arqui_web.tp_integrador1.service.loadersCSV;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import com.arqui_web.tp_integrador1.daos.ProductoDAO;
import com.arqui_web.tp_integrador1.model.Producto;

public class ProductoLoaderCSV {
	private ProductoDAO productoDAO;

	public ProductoLoaderCSV(ProductoDAO productoDAO) {
		super();
		this.productoDAO = productoDAO;
	}

	public void loadFromCSV(String fileName) {
		try (InputStream is = getClass().getClassLoader().getResourceAsStream(fileName)) {
			if (is == null) {
				System.err.println("Archivo no encontrado: " + fileName);
				return;
			}
			Reader reader = new InputStreamReader(is);
			CSVParser parser = CSVFormat.DEFAULT.withHeader().parse(reader);

			for (CSVRecord row : parser) {
				int id = Integer.parseInt(row.get("idProducto"));
				String nombre = row.get("nombre");
				float valor = Float.parseFloat(row.get("valor"));

				Producto p = new Producto(id, nombre, valor);
				productoDAO.insertProducto(p);
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
