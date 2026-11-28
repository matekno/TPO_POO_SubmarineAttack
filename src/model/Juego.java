package model;

import java.util.ArrayList;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import event.IJuegoListener;

public class Juego {
	public static final double ANCHO_MUNDO = 1000;
	private static final int PUNTOS_POR_VIDA_EXTRA = 500;
	private static final int PUNTOS_POR_NIVEL = 200;

	private final Submarino submarino;
	private Nivel nivel;
	private final List<Barco> barcos;
	private final List<Carga> cargas;

	private final List<IJuegoListener> listeners;
	private int puntos;
	private int proximaVidaExtra;
	private boolean terminado;

	public Juego(int nivelInicial) {
		submarino = new Submarino(ANCHO_MUNDO);
		nivel = new Nivel(new BarcoFactory(new Random(), ANCHO_MUNDO));
		for (int i = 1; i < nivelInicial; i++) {
			nivel = nivel.crearSiguiente(); // asi el nivel elegido arranca con su velocidad grosa, y no hay que hacer
											// otro constructor, ni arriesgar desvincularse de las constantes de nivel
		}
		barcos = new ArrayList<>();
		cargas = new ArrayList<>();

		listeners = new ArrayList<>();
		puntos = 0;
		proximaVidaExtra = PUNTOS_POR_VIDA_EXTRA;
		terminado = false;
	}

	public void agregarListener(IJuegoListener listener) {
		listeners.add(listener);
	}

	public void avanzar() {
		if (terminado) { // Si el nivel termino, no seguir
			return;
		}
		submarino.avanzar();
		moverBarcos();
		moverCargas();

		nivel.avanzar();
		if (nivel.puedeSalirBarco(barcos.size())) {
			barcos.add(nivel.crearBarco());
		}
		if (submarino.getVidas() <= 0) {
			terminado = true;
			for (IJuegoListener listener : listeners) {
				listener.juegoTerminado(puntos);
			}
		} else if (terminoElNivel()) {
			pasarDeNivel();
		}
	}

	private boolean terminoElNivel() {
		// Un nivel esta terminado cuando no quedan ni cargas ni barcos en el agua, ni
		// tampcoo quedan por salir nuevos barcos.
		return nivel.salieronTodosLosBarcos() && barcos.isEmpty() && cargas.isEmpty();
	}

	private void pasarDeNivel() {
		nivel = nivel.crearSiguiente();
		sumarPuntos(PUNTOS_POR_NIVEL);
		dispararEventoEmpezoNivel();
	}

	private void dispararEventoEmpezoNivel() {
		for (IJuegoListener listener : listeners) {
			listener.empezoNivel(nivel.getNumero());
		}
	}

	private void moverBarcos() {
		Iterator<Barco> iterador = barcos.iterator();
		while (iterador.hasNext()) {
			Barco barco = iterador.next();
			barco.avanzar();
			if (barco.puedeLanzarCarga()) {
				cargas.add(barco.lanzarCarga());
			}
			if (barco.terminoSusPasadas()) {
				iterador.remove();
			}
		}
	}

	private void moverCargas() { // La carga se mueve en cada tick.
		Iterator<Carga> iterador = cargas.iterator(); // Ojo con el iterator.
		while (iterador.hasNext()) {
			Carga carga = iterador.next();
			carga.avanzar();

			// Si la carga ya llego a su posicion de detonacion o el submarino se choca,
			if (carga.estaExplotada() == false
					&& (carga.llegoAlDetonador() == true || carga.seSuperponeCon(submarino) == true)) {
				if (carga.llegoAlDetonador()) {
					System.out.printf("  Explota por DETONADOR | x = %.1f m | y = %.1f m%n", carga.getX(),
							carga.getY());
				} else {
					System.out.printf("  Explota por CONTACTO  | x = %.1f m | y = %.1f m%n", carga.getX(),
							carga.getY());
				}
				carga.explotar();
				procesarExplosion(carga);
			}
			if (carga.terminoLaExplosion()) {
				iterador.remove();
			}
		}
	}

	private void procesarExplosion(Carga carga) {
		RangoImpacto rango = submarino.recibirExplosion(carga.getX(), carga.getY());
		if (rango.haceDano()) {
			for (IJuegoListener listener : listeners) {
				// Notifica a los listeners que el submarino fue danado
				listener.submarinoDaniado(submarino.getVida(), submarino.getVidas());
			}
		}
		sumarPuntos(rango.getPuntos());
	}

	private void sumarPuntos(int cantidad) {
		puntos += cantidad;
		for (IJuegoListener listener : listeners) {
			listener.puntosCambiaron(puntos);
		}

		// while y no if porque si de una vez se cruzan dos umbrales, se dan las dos
		// vidas.
		while (puntos >= proximaVidaExtra) {
			submarino.ganarVida();
			proximaVidaExtra += PUNTOS_POR_VIDA_EXTRA;
			for (IJuegoListener listener : listeners) {
				listener.vidaExtraGanada(submarino.getVidas());
			}
		}
	}

	public Submarino getSubmarino() {
		return submarino;
	}

	public List<Barco> getBarcos() {
		return Collections.unmodifiableList(barcos);
	}

	public List<Carga> getCargas() {
		return Collections.unmodifiableList(cargas);
	}

	public int getPuntos() {
		return puntos;
	}

	public int getNumeroNivel() {
		return nivel.getNumero();
	}
}