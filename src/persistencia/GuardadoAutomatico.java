package persistencia;

import event.IJuegoListener;
import model.Jugador;

// Escucha los eventos del juego y guarda el progreso del jugador.
public class GuardadoAutomatico implements IJuegoListener {
	private final Jugador jugador;
	private final ArchivoJugadores archivo;
	private int puntos;

	public GuardadoAutomatico(Jugador jugador, ArchivoJugadores archivo) {
		this.jugador = jugador;
		this.archivo = archivo;
		this.puntos = 0;
	}

	@Override
	public void puntosCambiaron(int puntos) {
		this.puntos = puntos;
	}

	@Override
	public void empezoNivel(int numero) {
		jugador.desbloquearNivel(numero);
		jugador.registrarPuntos(puntos);
		archivo.guardar(jugador);
	}

	@Override
	public void juegoTerminado(int puntos) {
		jugador.registrarPuntos(puntos);
		archivo.guardar(jugador);
	}
}