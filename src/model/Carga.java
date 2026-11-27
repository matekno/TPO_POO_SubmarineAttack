package model;

public class Carga extends ElementoJuego {
	public static final double DETONADOR_MINIMO = 300; // Alturas en Y (o mejor dicho profundidad).
	public static final double DETONADOR_MAXIMO = 700;
	private static final double ANCHO = 16; // Esta es la hitbox de la carga.
	private static final double ALTO = 16;
	private static final double DURACION_EXPLOSION = 30; // ticks que dura la explosion

	private final double velocidadCaida; // metros por tick
	private final double profundidadDetonacion;
	private boolean explotada;
	private double ticksExplosion;

	public Carga(double x, double velocidadCaida, double profundidadDetonacion) {
		super(x, 0, ANCHO, ALTO);
		this.velocidadCaida = velocidadCaida;
		this.profundidadDetonacion = profundidadDetonacion;
		this.explotada = false;
	}

	@Override
	public void avanzar() {
		if (explotada) {
			ticksExplosion--;
		} else {
			// Cae en linea recta y nunca pasa de la profundidad de su detonador
			y = Math.min(y + velocidadCaida, profundidadDetonacion);
		}
	}

	public boolean llegoAlDetonador() {
		return y >= profundidadDetonacion;
	}

	public void explotar() {
		explotada = true;
		ticksExplosion = DURACION_EXPLOSION;
	}

	public boolean estaExplotada() {
		return explotada;
	}

	public boolean terminoLaExplosion() {
		return explotada && ticksExplosion <= 0;
	}
}