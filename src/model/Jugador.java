package model;

public class Jugador {
	private final String nombre;
	private int record;
	private int nivelMaximo; // el nivel mas alto que desbloqueo, 1, 2, 3

	// Jugador nuevo: sin record y con solo el nivel 1 desbloqueado
	public Jugador(String nombre) {
		this.nombre = nombre;
		this.record = 0;
		this.nivelMaximo = 1;
	}

	// Jugador que ya estaba guardado en el archivo
	public Jugador(String nombre, int record, int nivelMaximo) {
		this.nombre = nombre;
		this.record = record;
		this.nivelMaximo = nivelMaximo;
	}

	public void registrarPuntos(int puntos) {
		if (puntos > record) {
			record = puntos;
		}
	}

	public void desbloquearNivel(int numero) {
		if (numero > nivelMaximo) {
			nivelMaximo = numero;
		}
	}

	public String getNombre() {
		return nombre;
	}

	public int getRecord() {
		return record;
	}

	public int getNivelMaximo() {
		return nivelMaximo;
	}
}
