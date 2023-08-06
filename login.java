package src;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.awt.event.ActionEvent;

public class login {

	private JFrame frame;
	private JTextField t1;
	private JPasswordField t2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					login window = new login();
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
	public login() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	public void exit() {
		//login window = new login();
		frame.setVisible(false);
	}
	
	
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 412, 354);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setForeground(new Color(255, 153, 204));
		panel.setBackground(new Color(255, 255, 204));
		panel.setBounds(0, 0, 398, 317);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		t1 = new JTextField();
		t1.setBounds(209, 105, 100, 29);
		panel.add(t1);
		t1.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("USER NAME");
		lblNewLabel.setBounds(104, 109, 78, 21);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("PASSWORD");
		lblNewLabel_1.setBounds(104, 165, 78, 21);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 12));
		panel.add(lblNewLabel_1);
		
		t2 = new JPasswordField();
		t2.setBounds(209, 162, 100, 29);
		panel.add(t2);
		
		JLabel lblNewLabel_2 = new JLabel("LOGIN");
		lblNewLabel_2.setBounds(167, 41, 53, 29);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 16));
		panel.add(lblNewLabel_2);
		
		JButton btnNewButton = new JButton("SUBMIT");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/PROJ","root","Tamiz@2003");
					Statement stmt= conn.createStatement();
					
					String sql="select * from user where u_name='"+t1.getText()+ "'and pass='"+t2.getText()+"';";
					ResultSet res=stmt.executeQuery(sql);
		
					if(res.next())
					{
					
						new Dashy().main(null);
						frame.dispose();
					}
					else
						JOptionPane.showMessageDialog(null,"invalid creds");
					
				} catch (ClassNotFoundException | SQLException e1) {
					e1.printStackTrace();
				}

			}
		});
		btnNewButton.setBounds(104, 246, 89, 21);
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(btnNewButton);
		

		JButton btnRegister = new JButton("REGISTER");
		btnRegister.setBounds(209, 246, 100, 21);
		btnRegister.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new register().main(null);
				frame.dispose();				
			}
		});
		btnRegister.setFont(new Font("Tahoma", Font.BOLD, 11));
		panel.add(btnRegister);
	}
}
