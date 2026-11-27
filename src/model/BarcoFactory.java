package model;

import java.util.Random;

public class BarcoFactory {
	private static final double VELOCIDAD_BARCOS = 2.5; // metros por tick
	private static final int MAXIMO_PASADAS = 3;
	private static final double VELOCIDAD_CAIDA = 1.5; // metros por tick

	private final Random random;
	private final double anchoMundo;

	public BarcoFactory(Random random, double anchoMundo) {
		this.random = random;
		this.anchoMundo = anchoMundo;
	}

	// El multiplicador lo define el nivel: 1 en el primero, 1.2 en el segundo, 1.44 en el tercero...
		public Barco crearBarco(double multiplicadorVelocidad) {
			boolean desdeIzquierda = random.nextBoolean();
			int pasadas = 1 + random.nextInt(MAXIMO_PASADAS);
			return new Barco(anchoMundo, desdeIzquierda, VELOCIDAD_BARCOS * multiplicadorVelocidad, pasadas,
					VELOCIDAD_CAIDA * multiplicadorVelocidad, random);
		}
}
