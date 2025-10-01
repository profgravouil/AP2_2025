import java.awt.EventQueue;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.List;

public class WB_biblio_correction {

	private JFrame frame;
	private ArrayList<Livre> listlivre = new ArrayList<Livre>();
	private JTextField textField_ISBN;
	private JTextField textField_titre;
	private JTextField textField_prix;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {



		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					WB_biblio_correction window = new WB_biblio_correction();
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
	public WB_biblio_correction() {
		Livre l1,l2;
		l1 = new Livre("11", "informatique JAVA", "Gravouil", 1000);
		listlivre.add(l1);
		l2 = new Livre("22", "ALGO", "Gravouil", 200);
		listlivre.add(l2);

		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 326);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblNewLabel = new JLabel("ISBN du Livre");
		lblNewLabel.setBounds(10, 25, 124, 14);
		frame.getContentPane().add(lblNewLabel);

		textField_ISBN = new JTextField();
		textField_ISBN.setBounds(144, 22, 111, 20);
		frame.getContentPane().add(textField_ISBN);
		textField_ISBN.setColumns(10);

		JLabel lblTitreDuLivre = new JLabel("Titre du Livre");
		lblTitreDuLivre.setBounds(10, 53, 124, 14);
		frame.getContentPane().add(lblTitreDuLivre);

		textField_titre = new JTextField();
		textField_titre.setColumns(10);
		textField_titre.setBounds(144, 50, 111, 20);
		frame.getContentPane().add(textField_titre);

		JLabel lblPrixDuLivre = new JLabel("Prix du Livre");
		lblPrixDuLivre.setBounds(10, 81, 124, 14);
		frame.getContentPane().add(lblPrixDuLivre);

		textField_prix = new JTextField();
		textField_prix.setColumns(10);
		textField_prix.setBounds(144, 78, 111, 20);
		frame.getContentPane().add(textField_prix);

		JLabel lblNewLabel_nbl = new JLabel("New label");
		lblNewLabel_nbl.setBounds(62, 175, 150, 14);
		frame.getContentPane().add(lblNewLabel_nbl);

		JButton btnNewButton_find = new JButton("Rechercher");
		btnNewButton_find.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String ISBN = textField_ISBN.getText();
				boolean trouve=false;
				for (int i=0;i!=listlivre.size();i++)
				{
					if(ISBN.equals(listlivre.get(i).getISBN()))
					{
						String titre = listlivre.get(i).getTitre();
						textField_titre.setText(titre);
						textField_prix.setText(listlivre.get(i).getPrix() + "€");
						trouve=true;
						i=listlivre.size()-1;
					}
				}
				if(trouve==false)
				{
					textField_titre.setText("erreur");
					textField_prix.setText("erreur");
				}

			}
		});
		btnNewButton_find.setBounds(295, 21, 111, 23);
		frame.getContentPane().add(btnNewButton_find);

		JButton btnNewButton_add = new JButton("Ajouter");

		btnNewButton_add.setBounds(106, 130, 89, 23);
		frame.getContentPane().add(btnNewButton_add);



		lblNewLabel_nbl.setText("Nombre de livre : "+listlivre.size());
		
		List list = new List();
		list.setBounds(144, 200, 213, 77);
		frame.getContentPane().add(list);


		for (int i=0;i!=listlivre.size();i++)
		{
			
			list.add(listlivre.get(i).getISBN() + " - " + listlivre.get(i).getTitre());
		}
		
		btnNewButton_add.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String ISBN;
				int prix;
				ISBN = textField_ISBN.getText();
				String titre = textField_titre.getText();
				if (textField_prix.getText().equals(""))
				{
					prix = 0;
				}
				else
				{
					prix = Integer.parseInt(textField_prix.getText());
				}
				Livre l;
				l=new Livre(ISBN,titre,null,prix);
				listlivre.add(l);

				//listlivre.add(new Livre(textField_ISBN.getText(),textField_titre.getText(),null,Integer.parseInt(textField_prix.getText())));

				lblNewLabel_nbl.setText("Nombre de livre : "+listlivre.size());
				list.add(ISBN + " - " + titre);

			}
		});

	}
}
