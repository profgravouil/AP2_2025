import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class welcome {

	private JFrame frame;
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					welcome window = new welcome();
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
	public welcome() {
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
		
		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setBounds(37, 57, 46, 14);
		frame.getContentPane().add(lblNewLabel);
		
		textField = new JTextField();
		textField.setBounds(105, 54, 86, 20);
		frame.getContentPane().add(textField);
		textField.setColumns(10);
		
		JLabel lblNewLabel_alert = new JLabel("New label");
		lblNewLabel_alert.setBounds(116, 117, 121, 14);
		frame.getContentPane().add(lblNewLabel_alert);
		
		JButton btnNewButton = new JButton("New button");
		
		btnNewButton.setBounds(283, 53, 89, 23);
		frame.getContentPane().add(btnNewButton);
		
		JLabel lblNewLabel_alert2 = new JLabel("New label");
		lblNewLabel_alert2.setBounds(244, 207, 108, 14);
		frame.getContentPane().add(lblNewLabel_alert2);
		
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String txt;
				txt=textField.getText();
				System.out.println(txt);
				lblNewLabel_alert.setText(txt);
				lblNewLabel_alert2.setText(txt);
	
			}
		});
	}
}
