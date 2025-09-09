package com.arqui_web.tp_integrador1.service.loadersCSV;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import com.arqui_web.tp_integrador1.daos.FacturaDAO;
import com.arqui_web.tp_integrador1.model.Factura;

public class FacturaLoaderCSV {
	private FacturaDAO facturaDAO;

	public FacturaLoaderCSV(FacturaDAO facturaDAO) {
		super();
		this.facturaDAO = facturaDAO;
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
				int idC = Integer.parseInt(row.get("idCliente"));

				Factura f = new Factura(idF, idC);
				facturaDAO.insertFactura(f);
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
