package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;

public class Ejercicio02 {

	private JFrame frmLibreriaByCarlos;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JComboBox comboBox;
	private JTextField textField;
	private JScrollPane scrollPane;
	private JTextArea textArea;
	private JButton btnNewButton;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio02 window = new Ejercicio02();
					window.frmLibreriaByCarlos.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio02() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmLibreriaByCarlos = new JFrame();
		frmLibreriaByCarlos.setTitle("Libreria by Carlos Yarleque");
		frmLibreriaByCarlos.setBounds(100, 100, 450, 300);
		frmLibreriaByCarlos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmLibreriaByCarlos.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Marca");
		lblNewLabel.setBounds(10, 10, 62, 12);
		frmLibreriaByCarlos.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(10, 32, 62, 12);
		frmLibreriaByCarlos.getContentPane().add(lblNewLabel_1);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Standford", "Alpha", "Justus", "Loro"}));
		comboBox.setBounds(106, 6, 96, 20);
		frmLibreriaByCarlos.getContentPane().add(comboBox);
		
		textField = new JTextField();
		textField.setBounds(106, 29, 96, 18);
		frmLibreriaByCarlos.getContentPane().add(textField);
		textField.setColumns(10);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 54, 416, 199);
		frmLibreriaByCarlos.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		btnNewButton = new JButton("Procesar");
		btnNewButton.setBounds(330, 6, 96, 20);
		frmLibreriaByCarlos.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Borrar");
		btnNewButton_1.setBounds(330, 28, 96, 20);
		frmLibreriaByCarlos.getContentPane().add(btnNewButton_1);
	}

}
