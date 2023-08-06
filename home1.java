package src;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class home1 extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String x,y,z;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					home1 frame = new home1("x", "x", "x");
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public home1(String x,String y,String z) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 762, 432);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		
		this.x = x;
		this.y = y;
		this.z = z;
		 new JFrame();
		setBounds(100, 100, 750, 432);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		getContentPane().setLayout(null);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 204, 204));
		panel.setBounds(0, 0, 736, 395);
		getContentPane().add(panel);
		panel.setLayout(null);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(255, 255, 255));
		panel_1.setBounds(0, 0, 736, 49);
		panel.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("✈️   AVAILABLE FLIGHTS ");
		lblNewLabel.setBackground(Color.WHITE);
		lblNewLabel.setForeground(Color.BLACK);
		lblNewLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
		lblNewLabel.setBounds(10, 0, 230, 49);
		panel_1.add(lblNewLabel);
		
		JLabel date = new JLabel(" ");
		date.setFont(new Font("SansSerif", Font.BOLD, 15));
		date.setBounds(506, 0, 230, 49);
		date.setText(x);
		panel_1.add(date);
		
		JLabel l1 = new JLabel("");
		l1.setFont(new Font("SansSerif", Font.BOLD, 15));
		l1.setBounds(48, 84, 178, 49);
		panel.add(l1);
		
		JLabel t1 = new JLabel("");
		t1.setFont(new Font("SansSerif", Font.BOLD, 15));
		t1.setBounds(358, 84, 178, 49);
		panel.add(t1);
		
		JLabel l2 = new JLabel("");
		l2.setFont(new Font("SansSerif", Font.BOLD, 15));
		l2.setBounds(48, 181, 178, 49);
		panel.add(l2);
		
		JLabel t2 = new JLabel("");
		t2.setFont(new Font("SansSerif", Font.BOLD, 15));
		t2.setBounds(358, 181, 178, 49);
		panel.add(t2);
		
		JLabel l3 = new JLabel("");
		l3.setFont(new Font("SansSerif", Font.BOLD, 15));
		l3.setBounds(48, 267, 178, 49);
		panel.add(l3);
		
		JLabel t3 = new JLabel("");
		t3.setFont(new Font("SansSerif", Font.BOLD, 15));
		t3.setBounds(358, 267, 178, 49);
		panel.add(t3);
		
		HashMap<Integer, JLabel> rm=new HashMap();
		rm.put(1, l1);
		rm.put(2, l2);
		rm.put(3, l3);
		HashMap<Integer, JLabel> rm2=new HashMap();
		rm2.put(1, t1);
		rm2.put(2, t2);
		rm2.put(3, t3);
		
		
		JButton b1 = new JButton("Book now");
		b1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String X=rm.get(1).getText();
				new flight(X).setVisible(true);
				dispose();
			}
		});
		b1.setFont(new Font("SansSerif", Font.BOLD, 12));
		b1.setBounds(610, 100, 116, 33);
		b1.setVisible(false);
		panel.add(b1);
		
		JButton b2 = new JButton("Book now");
		b2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
					String X=rm.get(2).getText();
					new flight(X).setVisible(true);
					dispose();
				
			}
		});
		b2.setFont(new Font("SansSerif", Font.BOLD, 12));
		b2.setBounds(610, 181, 116, 33);
		b2.setVisible(false);
		panel.add(b2);
		
		JButton b3 = new JButton("Book now");
		b3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
					String X=rm.get(3).getText();
					new flight(X).setVisible(true);
					dispose();
				
			}
		});
		b3.setFont(new Font("SansSerif", Font.BOLD, 12));
		b3.setBounds(610, 267, 116, 33);
		b3.setVisible(false);
		panel.add(b3);
//		System.out.println(x);
//		System.out.println(y);
//		System.out.println(z);
		HashMap<Integer, JButton> rm3=new HashMap();
		rm3.put(1, b1);
		rm3.put(2, b2);
		rm3.put(3, b3);
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/PROJ","root","Tamiz@2003");
		Statement stmt= conn.createStatement();
		String sql1 = "select* from flight where tdate='"+x+"'and dest='"+y+"'and origin='"+z+"';";
		ResultSet res=stmt.executeQuery(sql1);
		int i=1;
	//System.out.println(res.);
		while(res.next()) {

			//System.out.println("pleasee");
			String flight = res.getString(2);
			String time = res.getString(6);
			if(rm.containsKey(i)&& rm2.containsKey(i)) {
			rm.get(i).setText(flight);
			rm2.get(i).setText(time);
			rm3.get(i).setVisible(true);
			
			i++;
			}
		}
	    }
		catch(ClassNotFoundException | SQLException e1) {
					e1.printStackTrace();	
				}
	}

}
