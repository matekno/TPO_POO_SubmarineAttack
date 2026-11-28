package persistencia;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import model.Jugador;

import java.util.HashMap;

public class ArchivoJugadores {

	private static final String SEPARADOR = ";";

	private final Path ruta;

	public ArchivoJugadores(String nombreArchivo) {
		ruta = Path.of(nombreArchivo);
	}

	// Devuelve el jugador guardado con ese nombre, o uno nuevo si no existe
	public Jugador cargar(String nombre) {
		Jugador jugador = leerTodos().get(nombre);
		if (jugador == null) {
			jugador = new Jugador(nombre);
		}
		return jugador;
	}

	// Reescribe el archivo entero con los datos actualizados de este jugador
	public void guardar(Jugador jugador) {
		Map<String, Jugador> jugadores = leerTodos();
		jugadores.put(jugador.getNombre(), jugador);

		List<String> lineas = new ArrayList<>();
		for (Jugador j : jugadores.values()) {
			lineas.add(j.getNombre() + SEPARADOR + j.getRecord() + SEPARADOR + j.getNivelMaximo());
		}

		try {
			Files.write(ruta, lineas);
		} catch (IOException e) {
			System.err.println("No se pudo guardar el archivo de jugadores: " + e.getMessage());
		}
	}

	// HashMap para buscar y reemplazar jugadores por nombre
	private Map<String, Jugador> leerTodos() {
		Map<String, Jugador> jugadores = new HashMap<>();
		if (!Files.exists(ruta)) {
			return jugadores; // la primera vez todavia no hay archivo
		}

		try {
			for (String linea : Files.readAllLines(ruta)) {
				String[] partes = linea.split(SEPARADOR);
				if (partes.length == 3) {
					Jugador jugador = new Jugador(partes[0], Integer.parseInt(partes[1]), Integer.parseInt(partes[2]));
					jugadores.put(jugador.getNombre(), jugador);
				}
			}
		} catch (IOException | NumberFormatException e) {
			System.err.println("No se pudo leer el archivo de jugadores: " + e.getMessage());
		}
		return jugadores;
	}
}