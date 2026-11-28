package view;

import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.Dimension;
import javax.swing.JButton;

public class GameOverPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JLabel lblPuntos;
	private JButton btnVolverAlMenu;

	/**
	 * Create the panel.
	 */
	public GameOverPanel() {
		setPreferredSize(new Dimension(810, 750));
		setBackground(new Color(0, 51, 102));
		setLayout(null);
		
		JLabel lblGameOver = new JLabel("GAME OVER");
		lblGameOver.setHorizontalAlignment(SwingConstants.CENTER);
		lblGameOver.setForeground(new Color(254, 255, 255));
		lblGameOver.setFont(new Font("Lucida Grande", Font.PLAIN, 69));
		lblGameOver.setBounds(6, 242, 800, 60);
		add(lblGameOver);
		
		lblPuntos = new JLabel("Puntos: 0");
		lblPuntos.setFont(new Font("Lucida Grande", Font.PLAIN, 24));
		lblPuntos.setForeground(new Color(254, 255, 255));
		lblPuntos.setBackground(new Color(238, 238, 238));
		lblPuntos.setHorizontalAlignment(SwingConstants.CENTER);
		lblPuntos.setBounds(0, 320, 800, 40);
		add(lblPuntos);
		
		btnVolverAlMenu = new JButton("VOLVER A MENU");
		btnVolverAlMenu.setBounds(325, 370, 150, 40);
		add(btnVolverAlMenu);

	}
	public JButton getbtnVolverAlMenu() {
		return btnVolverAlMenu;
	}
	
	public void mostrarPuntos(int puntos) {
		lblPuntos.setText("Puntos: " + puntos);
	}
}
