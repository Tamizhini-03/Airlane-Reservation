package src;


import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import javax.swing.event.AncestorEvent;
import javax.swing.event.AncestorListener;

public class gui implements AncestorListener, ActionListener {
	
	public static JFrame frame;
	public static JPanel panel;
	public static JLabel label,label2,label3;
	public static JTextField tx;
	public static JPasswordField pass;
	public static JButton back1;
	public static void main(String args[])
	{
		frame=new JFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(500,500);
		panel=new JPanel();
		panel.setSize(500,500);
		panel.setBackground(Color.LIGHT_GRAY);
		frame.add(panel);
		frame.setVisible(true);
		label=new JLabel("tamizhini");
		
		panel.setLayout(null);
		label.setBounds(180, 5, 150,150 );
		
		label.setFont(new Font(Font.SANS_SERIF,Font.ITALIC,25));
		panel.add(label);
		label2=new JLabel("Login");
		label2.setBounds(150, 150, 100, 25);
		panel.add(label2);
		label3=new JLabel("Password");
		label3.setBounds(125,200,100,25);
		pass=new JPasswordField();
		pass.setBounds(200,200,100,25);
		panel.add(pass);
		panel.add(label3);
		tx=new JTextField();
		tx.setBounds(200, 150, 100, 25);
		back1=new JButton("submit");
		back1.setBounds(175,250,75,25);
		back1.addActionListener(new gui());
		panel.add(back1);
		panel.add(tx);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		String login=tx.getText();
		String passy=pass.getText();
		System.out.println(login+" "+passy);
		if((passy.equals("korangy"))&&(login.equals("dooo")) )
		{
			JOptionPane.showMessageDialog(back1, "saddy");
		}
		else
		{
			JOptionPane.showMessageDialog(back1, "wrong saddy nee poooo");
		}
	}
	
}