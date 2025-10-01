import java.awt.EventQueue;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JList;
import java.awt.List;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class biblio {

	private JFrame frame;
	private ArrayList<Livre> lstlivre = new ArrayList<Livre>();
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					biblio window = new biblio();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public biblio() {
		
		Livre livre1 = new Livre("1111111","titre 1", "auteur 1", 1);
		Livre livre2 = new Livre("2222222","titre 2", "auteur 2", 2);
		Livre livre3 = new Livre("333","titre 3", "auteur 2", 2);
		Livre livre4 = new Livre("444","titre 4", "auteur 2", 2);
		lstlivre.add(livre1);
		lstlivre.add(livre2);
		lstlivre.add(livre3);
		lstlivre.add(livre4);
		
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();


		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Nombre de livre :");
		lblNewLabel.setBounds(22, 21, 102, 14);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_nblivre = new JLabel("New label");
		lblNewLabel_nblivre.setBounds(160, 21, 71, 14);
		frame.getContentPane().add(lblNewLabel_nblivre);
		lblNewLabel_nblivre.setText(String.valueOf(lstlivre.size()));
		
		textField = new JTextField();

		textField.setBounds(102, 64, 86, 20);
		frame.getContentPane().add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(102, 96, 86, 20);
		frame.getContentPane().add(textField_1);
		textField_1.setColumns(10);
		
		textField_2 = new JTextField();
		textField_2.setBounds(102, 128, 86, 20);
		frame.getContentPane().add(textField_2);
		textField_2.setColumns(10);
		
		JButton btnNewButton = new JButton("New button");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton.setBounds(71, 177, 89, 23);
		frame.getContentPane().add(btnNewButton);

		List list_1 = new List();
		list_1.setBounds(255, 113, 110, 60);
		frame.getContentPane().add(list_1);
		list_1.add("test");
	}
}
