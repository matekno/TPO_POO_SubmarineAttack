package view;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;

public class MenuPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JButton btnIngresar;
	private JButton btnNivel1;
	private JButton btnNivel3;
	private JButton btnNivel2;
	private JLabel lblRecord;
	private JTextField txtNombre;

	/**
	 * Create the panel.
	 */
	public MenuPanel() {
		setPreferredSize(new Dimension(800, 750));

		setLayout(null);

		JLabel lblTitulo = new JLabel("SUBMARINE ATTACK");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(new Color(254, 255, 255));
		lblTitulo.setFont(new Font("Lucida Grande", Font.BOLD, 48));
		lblTitulo.setBounds(0, 160, 800, 70);
		add(lblTitulo);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setForeground(new Color(254, 255, 255));
		lblNombre.setFont(new Font("Lucida Grande", Font.BOLD, 16));
		lblNombre.setBounds(240, 280, 80, 30);
		add(lblNombre);

		txtNombre = new JTextField();
		txtNombre.setBounds(320, 280, 240, 30);
		add(txtNombre);
		txtNombre.setColumns(10);

		btnIngresar = new JButton("Ingresar!");
		btnIngresar.setBounds(320, 320, 240, 35);
		add(btnIngresar);

		lblRecord = new JLabel("Record: 0");
		lblRecord.setForeground(new Color(254, 255, 255));
		lblRecord.setHorizontalAlignment(SwingConstants.CENTER);
		lblRecord.setFont(new Font("Lucida Grande", Font.BOLD, 18));
		lblRecord.setBounds(0, 390, 800, 30);
		add(lblRecord);

		btnNivel1 = new JButton("Nivel 1");
		btnNivel1.setEnabled(false);
		btnNivel1.setBounds(190, 440, 120, 45);
		add(btnNivel1);

		btnNivel2 = new JButton("Nivel 2");
		btnNivel2.setEnabled(false);
		btnNivel2.setBounds(340, 440, 120, 45);
		add(btnNivel2);

		btnNivel3 = new JButton("Nivel 3");
		btnNivel3.setEnabled(false);
		btnNivel3.setBounds(490, 440, 120, 45);
		add(btnNivel3);

		JLabel lblFondo = new JLabel("");
		lblFondo.setIcon(new ImageIcon(MenuPanel.class.getResource("/img/fondo_menu.png")));
		lblFondo.setBounds(0, 0, 800, 750);
		add(lblFondo);

	}

	public void mostrarJugador(String nombre, int record, int nivelMaximo) {
		lblRecord.setText(nombre + "  |  Récord: " + record + " puntos");
		lblRecord.setVisible(true);
		btnNivel1.setEnabled(true);
		btnNivel2.setEnabled(nivelMaximo >= 2);
		btnNivel3.setEnabled(nivelMaximo >= 3);
	}

	public String getNombre() {
		return txtNombre.getText().trim();
	}

	public JButton getBtnIngresar() {
		return btnIngresar;
	}

	public JButton getBtnNivel1() {
		return btnNivel1;
	}

	public JButton getBtnNivel3() {
		return btnNivel3;
	}

	public JButton getBtnNivel2() {
		return btnNivel2;
	}
}
