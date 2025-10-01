import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class test {

	private JFrame frame;
	private JTextField textField_facto;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					test window = new test();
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
	public test() {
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
		
		textField_facto = new JTextField();
		textField_facto.setBounds(218, 60, 86, 20);
		frame.getContentPane().add(textField_facto);
		textField_facto.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Veuillez entrer un nombre");
		lblNewLabel.setBounds(23, 63, 137, 14);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_facto = new JLabel("");
		lblNewLabel_facto.setBounds(218, 127, 46, 14);
		frame.getContentPane().add(lblNewLabel_facto);
		
		JButton btnNewButton = new JButton("FACTO");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nbS = textField_facto.getText();
				int nb = factorielle(Integer.parseInt(nbS));
				lblNewLabel_facto.setText(String.valueOf(nb));
				
				
			}
		});

		btnNewButton.setBounds(90, 127, 89, 23);
		frame.getContentPane().add(btnNewButton);
	}
	public static int factorielle(int nb) {
		int res=nb;
		for (int i=nb-1; i!=0; i--) {
			res=res*i;
		}
		return res;
	}
}
