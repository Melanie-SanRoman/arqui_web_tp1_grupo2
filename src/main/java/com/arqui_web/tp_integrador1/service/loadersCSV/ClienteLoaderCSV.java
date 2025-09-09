package com.arqui_web.tp_integrador1.service.loadersCSV;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import com.arqui_web.tp_integrador1.daos.ClienteDAO;
import com.arqui_web.tp_integrador1.model.Cliente;

public class ClienteLoaderCSV {
	private ClienteDAO clienteDAO;

	public ClienteLoaderCSV(ClienteDAO clienteDAO) {
		super();
		this.clienteDAO = clienteDAO;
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
				int id = Integer.parseInt(row.get("idCliente"));
				String nombre = row.get("nombre");
				String email = row.get("email");

				Cliente c = new Cliente(id, nombre, email);
				clienteDAO.insertCliente(c);
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
