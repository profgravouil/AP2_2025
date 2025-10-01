import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class exo2 {

	private JFrame frame;
	private JTextField textField_nb1;
	private JTextField textField_nb2;
	private JTextField textField_total;
	private int operation;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					exo2 window = new exo2();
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
	public exo2() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		operation=1;
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		textField_nb1 = new JTextField();
		textField_nb1.setBounds(10, 97, 86, 20);
		frame.getContentPane().add(textField_nb1);
		textField_nb1.setColumns(10);

		textField_nb2 = new JTextField();
		textField_nb2.setBounds(164, 97, 86, 20);
		frame.getContentPane().add(textField_nb2);
		textField_nb2.setColumns(10);

		textField_total = new JTextField();
		textField_total.setBounds(311, 97, 86, 20);
		frame.getContentPane().add(textField_total);
		textField_total.setColumns(10);
		JButton btnNewButton_div = new JButton("/");
		JButton btnNewButton_plus = new JButton("+");
		JButton btnNewButton_moins = new JButton("-");
		JButton btnNewButton_fois = new JButton("*");
		btnNewButton_moins.setBackground(new Color(240, 240, 240));
		btnNewButton_fois.setBackground(new Color(240, 240, 240));
		btnNewButton_plus.setBackground(new Color(240, 240, 240));
		btnNewButton_div.setBackground(new Color(240, 240, 240));
		btnNewButton_plus.setBackground(new Color(0, 255, 128));
		btnNewButton_plus.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				operation=1;
				btnNewButton_moins.setBackground(new Color(240, 240, 240));
				btnNewButton_plus.setBackground(new Color(0, 255, 128));
				btnNewButton_fois.setBackground(new Color(240, 240, 240));
				btnNewButton_div.setBackground(new Color(240, 240, 240));
			}
		});
		btnNewButton_plus.setBounds(104, 54, 41, 40);
		frame.getContentPane().add(btnNewButton_plus);


		btnNewButton_moins.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				operation=2;
				btnNewButton_moins.setBackground(new Color(0, 255, 128));
				btnNewButton_plus.setBackground(new Color(240, 240, 240));
				btnNewButton_fois.setBackground(new Color(240, 240, 240));
				btnNewButton_div.setBackground(new Color(240, 240, 240));
			}
		});
		btnNewButton_moins.setBounds(104, 96, 41, 40);
		frame.getContentPane().add(btnNewButton_moins);


		btnNewButton_div.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				operation=3;
				btnNewButton_moins.setBackground(new Color(240, 240, 240));
				btnNewButton_div.setBackground(new Color(0, 255, 128));
				btnNewButton_fois.setBackground(new Color(240, 240, 240));
				btnNewButton_plus.setBackground(new Color(240, 240, 240));
			}
		});
		btnNewButton_div.setBounds(104, 139, 41, 40);
		frame.getContentPane().add(btnNewButton_div);


		btnNewButton_fois.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				operation=4;
				btnNewButton_moins.setBackground(new Color(240, 240, 240));
				btnNewButton_fois.setBackground(new Color(0, 255, 128));
				btnNewButton_plus.setBackground(new Color(240, 240, 240));
				btnNewButton_div.setBackground(new Color(240, 240, 240));
			}
		});
		btnNewButton_fois.setBounds(104, 184, 41, 40);
		frame.getContentPane().add(btnNewButton_fois);

		JButton btnNewButton_equal = new JButton("=");
		btnNewButton_equal.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int nb1 = Integer.parseInt(textField_nb1.getText());
				int nb2 = Integer.parseInt(textField_nb2.getText());
				float total=0;
				switch (operation) {
				case 1 : total=nb1+nb2;break;
				case 2 : total=nb1-nb2;break;
				case 3 : total=nb1/nb2;break;
				case 4 : total=nb1*nb2;break;
				}
				textField_total.setText(String.valueOf(total));
			}
		});
		btnNewButton_equal.setBounds(259, 96, 41, 23);
		frame.getContentPane().add(btnNewButton_equal);
	}

}
