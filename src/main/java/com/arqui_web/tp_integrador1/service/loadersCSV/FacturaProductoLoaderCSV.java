package com.arqui_web.tp_integrador1.service.loadersCSV;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import com.arqui_web.tp_integrador1.daos.FacturaProductoDAO;
import com.arqui_web.tp_integrador1.model.FacturaProducto;

public class FacturaProductoLoaderCSV {
	private FacturaProductoDAO facturaProductoDAO;

	public FacturaProductoLoaderCSV(FacturaProductoDAO facturaProductoDAO) {
		super();
		this.facturaProductoDAO = facturaProductoDAO;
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
				int idF = Integer.parseInt(row.get("idFactura"));
				int idP = Integer.parseInt(row.get("idProducto"));
				int cant = Integer.parseInt(row.get("cantidad"));
				
				FacturaProducto fp = new FacturaProducto(idF, idP, cant);
				facturaProductoDAO.insertFacturaProducto(fp);
			}
			
		} catch (IOException e) {
            e.printStackTrace();
        }
	}

}
