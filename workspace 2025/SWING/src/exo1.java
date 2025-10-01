import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class exo1 {

	private JFrame frame;
	private JTextField textField_nb1;
	private JTextField textField_nb2;
	private JTextField textField_total;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					exo1 window = new exo1();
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
	public exo1() {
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
		
		textField_nb1 = new JTextField();
		textField_nb1.setBounds(26, 83, 67, 53);
		frame.getContentPane().add(textField_nb1);
		textField_nb1.setColumns(10);
		
		textField_nb2 = new JTextField();
		textField_nb2.setColumns(10);
		textField_nb2.setBounds(158, 83, 67, 53);
		frame.getContentPane().add(textField_nb2);
		
		textField_total = new JTextField();
		textField_total.setBounds(327, 99, 86, 20);
		frame.getContentPane().add(textField_total);
		textField_total.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("+");
		lblNewLabel.setBounds(121, 101, 27, 17);
		frame.getContentPane().add(lblNewLabel);
		
		JButton btnNewButton = new JButton("=");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nb1,nb2;
				nb1=textField_nb1.getText();
				nb2=textField_nb2.getText();
				int total;
				total = Integer.parseInt(textField_nb1.getText()) + Integer.parseInt(textField_nb2.getText()) ;
				textField_total.setText(String.valueOf(total));
				
				//textField_total.setText(String.valueOf( Integer.parseInt(textField_nb1.getText()) + Integer.parseInt(textField_nb2.getText()) ));
				
				
			}
		});
		btnNewButton.setBounds(235, 90, 67, 38);
		frame.getContentPane().add(btnNewButton);
	}

}
