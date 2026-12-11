package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.DefaultComboBoxModel;

public class Ejericio01 {

	private JFrame frmMochilsByCarlos;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JComboBox comboBox;
	private JTextField textField;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejericio01 window = new Ejericio01();
					window.frmMochilsByCarlos.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejericio01() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */ w Jtextfiel();

	private void initialize() {
		frmMochilsByCarlos = new JFrame();
		frmMochilsByCarlos.setTitle("Mochila by Carlos Yarleque");
		frmMochilsByCarlos.setBounds(100, 100, 456, 312);
		frmMochilsByCarlos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmMochilsByCarlos.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Modelo");
		lblNewLabel.setBounds(10, 14, 56, 12);
		frmMochilsByCarlos.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(10, 36, 56, 12);
		frmMochilsByCarlos.getContentPane().add(lblNewLabel_1);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Sherman", "Faguo", "Aldo", "Suburban"}));
		comboBox.setBounds(76, 10, 132, 20);
		frmMochilsByCarlos.getContentPane().add(comboBox);
		
		textField = new JTextField();
		textField.setBounds(76, 33, 132, 18);
		frmMochilsByCarlos.getContentPane().add(textField);
		textField.setColumns(10);
		
		btnNewButton = new JButton("Procesar");
		btnNewButton.setBounds(330, 10, 96, 20);
		frmMochilsByCarlos.getContentPane().add(btnNewButton);
		
		btnNewButton_1 = new JButton("Limpiar");
		btnNewButton_1.setBounds(330, 32, 96, 20);
		frmMochilsByCarlos.getContentPane().add(btnNewButton_1);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 63, 416, 190);
		frmMochilsByCarlos.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
	}
}
