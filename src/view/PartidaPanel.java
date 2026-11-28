package view;

import javax.swing.JPanel;

import controller.JuegoController;

import java.awt.BorderLayout;

public class PartidaPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private HUDPanel hudPanel;
	private GamePanel gamePanel;

	/**
	 * Create the panel.
	 */
	public PartidaPanel() {
		setLayout(new BorderLayout(0, 0));

		hudPanel = new HUDPanel();
		add(hudPanel, BorderLayout.NORTH);

		gamePanel = new GamePanel();
		add(gamePanel, BorderLayout.CENTER);

	}

	public void iniciar(JuegoController controller) {
		controller.agregarJuegoListener(hudPanel);
		controller.agregarJuegoListener(gamePanel);
		gamePanel.iniciar(controller);
	}

}
