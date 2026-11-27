package model;

public class Nivel {
    private static final int BARCOS_POR_SERIE = 12;
    private static final int MAXIMO_BARCOS_EN_PANTALLA = 3;
    private static final int DEMORA_ENTRE_BARCOS = 90; // ticks
    private static final double AUMENTO_VELOCIDAD = 1.2; // cada nivel va un 20% mas rapido que el anterior

    private final int numero;
    private final double multiplicadorVelocidad;
    private final BarcoFactory barcoFactory;
    private int barcosPorSalir;
    private int ticksParaProximoBarco;

    // Crea el primer nivel
    public Nivel(BarcoFactory barcoFactory) {
        this.numero = 1;
        this.multiplicadorVelocidad = 1.0;
        this.barcoFactory = barcoFactory;
        barcosPorSalir = BARCOS_POR_SERIE;
        ticksParaProximoBarco = DEMORA_ENTRE_BARCOS;
    }

    // Lo usa crearSiguiente() para armar los niveles que vienen despues
    private Nivel(int numero, double multiplicadorVelocidad, BarcoFactory barcoFactory) {
        this.numero = numero;
        this.multiplicadorVelocidad = multiplicadorVelocidad;
        this.barcoFactory = barcoFactory;
        barcosPorSalir = BARCOS_POR_SERIE;
        ticksParaProximoBarco = DEMORA_ENTRE_BARCOS;
    }

    public Nivel crearSiguiente() {
        return new Nivel(numero + 1, multiplicadorVelocidad * AUMENTO_VELOCIDAD, barcoFactory);
    }

    public void avanzar() {
        ticksParaProximoBarco--;
    }

    public boolean puedeSalirBarco(int barcosEnPantalla) {
        return barcosPorSalir > 0
                && barcosEnPantalla < MAXIMO_BARCOS_EN_PANTALLA
                && ticksParaProximoBarco <= 0;
    }

    public boolean salieronTodosLosBarcos() {
        return barcosPorSalir == 0;
    }

    public Barco crearBarco() {
        barcosPorSalir--;
        ticksParaProximoBarco = DEMORA_ENTRE_BARCOS;
        Barco barco = barcoFactory.crearBarco(multiplicadorVelocidad);
        System.out.println("Sale un barco nuevo. Quedan por salir: " + barcosPorSalir);
        return barco;
    }

    public int getNumero() {
        return numero;
    }
}