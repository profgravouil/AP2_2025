import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class TD_devineNombre {

	private JFrame frame;
	private JTextField textField_nbU;
	private int nbPC;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {

		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TD_devineNombre window = new TD_devineNombre();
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
	public TD_devineNombre() {

		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		nbPC=(int)(Math.random()*(100-1)+1);
		System.out.println(nbPC);
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		textField_nbU = new JTextField();
		textField_nbU.setBounds(174, 49, 86, 20);
		frame.getContentPane().add(textField_nbU);
		textField_nbU.setColumns(10);

		JLabel lblNewLabel = new JLabel("Entre le nombre à deviner :");
		lblNewLabel.setBounds(10, 52, 154, 14);
		frame.getContentPane().add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("JEU : DEVINE LE NOMBRE ENTRE 0 ET 100 ???");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_1.setForeground(Color.MAGENTA);
		lblNewLabel_1.setBounds(56, 11, 319, 27);
		frame.getContentPane().add(lblNewLabel_1);

		JButton btnNewButton_devine = new JButton("?");

		btnNewButton_devine.setBounds(184, 80, 63, 64);
		frame.getContentPane().add(btnNewButton_devine);

		JLabel lblNewLabel_info = new JLabel("En attente de saisie d'un nombre");
		lblNewLabel_info.setBounds(45, 164, 330, 14);
		frame.getContentPane().add(lblNewLabel_info);
		
		JButton btnNewButton_restart = new JButton("Recommencer !");
		btnNewButton_restart.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				nbPC=(int)(Math.random()*(100-1)+1);
				System.out.println(nbPC);
				btnNewButton_restart.setVisible(false);
				lblNewLabel_info.setText("En attente de saisie d'un nombre");
				textField_nbU.setText("");
			}
		});
		btnNewButton_restart.setBounds(75, 209, 236, 23);
		frame.getContentPane().add(btnNewButton_restart);

		btnNewButton_devine.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int nbU = Integer.parseInt(textField_nbU.getText());
				if(nbU<nbPC) 
				{
					lblNewLabel_info.setText("Raté ! Trop petit, Essaye Encore !!");
				}
				else
					if (nbU>nbPC)
					{
						lblNewLabel_info.setText("Raté ! Trop grand, Essaye Encore !!");
					}
					else
					{
						lblNewLabel_info.setText("Gagné !!!");
						btnNewButton_restart.setVisible(true);
					}

			}
		});

		btnNewButton_restart.setVisible(false);


	}
}
