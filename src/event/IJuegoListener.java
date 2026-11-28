package event;

// La implementan las clases que quieren enterarse de lo que pasa en el juego.
// Los metodos son default (vacios) para que cada una implemente solo los que le interesan. Sin default habria que implementar de forma vacia los eventos no usados en esa clase, o sea una pavada,.
// Esto cumple con segregacion de interfaces (Isp), que algo mejor ser[ia implementar una interfaz por cada evento.

// En Juego se van a disparar esos eventos. 
// HUDPanel, GamePanel y MainWindow y tambien GuardadoAutomatico implementan esta interfaz y son las que tienen que hacer acciones segun evento.

public interface IJuegoListener {
	default void submarinoDaniado(int vida, int vidas) {
	}

	default void vidaExtraGanada(int vidas) {
	}

	default void puntosCambiaron(int puntos) {
	}

	default void empezoNivel(int numero) {
	}

	default void juegoTerminado(int puntos) {
	}
}