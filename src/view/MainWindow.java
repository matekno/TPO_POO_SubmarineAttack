package view;

import java.awt.BorderLayout;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import controller.JuegoController;
import controller.SesionController;

import event.IJuegoListener;

public class MainWindow extends JFrame implements IJuegoListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private SesionController sesion;
	private MenuPanel menuPanel;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainWindow frame = new MainWindow();
					frame.pack(); // Ajusta al tamano adecuado. Esto cuando lo haga responsive vuela.
					frame.setLocationRelativeTo(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MainWindow() {
		setResizable(false);
		setTitle("Submarine Attack");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(null);
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		menuPanel = new MenuPanel();
		contentPane.add(menuPanel, BorderLayout.NORTH);

		sesion = new SesionController();
		conectarMenu();

	}

	private void conectarMenu() {
		menuPanel.getBtnIngresar().addActionListener(e -> iniciarSesion());
		menuPanel.getBtnNivel1().addActionListener(e -> empezarPartida(1));
		menuPanel.getBtnNivel2().addActionListener(e -> empezarPartida(2));
		menuPanel.getBtnNivel3().addActionListener(e -> empezarPartida(3));
	}

	private void iniciarSesion() {
		String nombre = menuPanel.getNombre();
		if (nombre.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Ingresá tu nombre para jugar");
			return;
		}
		sesion.iniciarSesion(nombre);
		actualizarMenu();
	}

	// Muestra el record y habilita los niveles segun lo que tiene guardado el
	// jugador
	private void actualizarMenu() {
		menuPanel.mostrarJugador(sesion.getNombre(), sesion.getRecord(), sesion.getNivelMaximo());
	}

	private void empezarPartida(int nivel) {
		JuegoController partida = sesion.crearPartida(nivel);
		partida.agregarJuegoListener(this);
		PartidaPanel partidaPanel = new PartidaPanel();
		mostrarPantalla(partidaPanel);
		partidaPanel.iniciar(partida);
	}

	@Override
	public void juegoTerminado(int puntos) {
		GameOverPanel gameOverPanel = new GameOverPanel();
		gameOverPanel.mostrarPuntos(puntos);
		gameOverPanel.getbtnVolverAlMenu().addActionListener(e -> volverAlMenu());
		mostrarPantalla(gameOverPanel);
	}

	// Para cuando vuelve, el guardado automatico ya actualizo el record y los niveles
	private void volverAlMenu() {
		actualizarMenu();
		mostrarPantalla(menuPanel);
	}

	private void mostrarPantalla(JPanel pantalla) {
		contentPane.removeAll();
		contentPane.add(pantalla, BorderLayout.CENTER);
		contentPane.revalidate();
		contentPane.repaint();
	}
}
