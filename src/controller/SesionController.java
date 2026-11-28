package controller;

import model.Jugador;
import persistencia.ArchivoJugadores;
import persistencia.GuardadoAutomatico;

// Maneja quien esta jugando: el login y el progreso guardado
public class SesionController {
	private static final String NOMBRE_ARCHIVO = "jugadores.txt";

	private final ArchivoJugadores archivo;
	private Jugador jugador;

	public SesionController() {
		archivo = new ArchivoJugadores(NOMBRE_ARCHIVO);
	}

	public void iniciarSesion(String nombre) {
		jugador = archivo.cargar(nombre);
	}

	// Cada partida nueva lleva su propio guardado automatico
	public JuegoController crearPartida(int nivelInicial) {
		JuegoController partida = new JuegoController(nivelInicial);
		partida.agregarJuegoListener(new GuardadoAutomatico(jugador, archivo));
		return partida;
	}

	public String getNombre() {
		return jugador.getNombre();
	}

	public int getRecord() {
		return jugador.getRecord();
	}

	public int getNivelMaximo() {
		return jugador.getNivelMaximo();
	}
}