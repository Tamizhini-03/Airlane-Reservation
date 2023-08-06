package src;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.Font;

public class flight extends JFrame {

	private JPanel contentPane;

	String fid;
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					flight frame = new flight("abcd");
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
	public flight(String x) {
		this.fid=x;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);
		
	    new JFrame();
		setBounds(100, 100, 852, 739);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(135, 206, 235));
		panel.setBounds(0, 0, 838, 692);
		getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel p = new JLabel("");
		p.setIcon(new ImageIcon("D:\\Downloads - Chrome\\what5.png"));
		p.setBackground(new Color(255, 255, 255));
		p.setBounds(0, 0, 836, 702);
		panel.add(p);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(369, 140, 95, 418);
		panel.add(panel_1);
		panel_1.setLayout(null);
		
		JRadioButton s3 = new JRadioButton("");
		s3.setBackground(new Color(255, 255, 255));
		s3.setBounds(3, 80, 21, 21);
		panel_1.add(s3);
		
		JRadioButton s7 = new JRadioButton("");
		s7.setBackground(new Color(255, 255, 255));
		s7.setBounds(3, 113, 21, 21);
		panel_1.add(s7);
		
		JRadioButton s8 = new JRadioButton("");
		s8.setBackground(new Color(255, 255, 255));
		s8.setBounds(3, 149, 21, 21);
		panel_1.add(s8);
		
		JRadioButton s9 = new JRadioButton("");
		s9.setBackground(new Color(255, 255, 255));
		s9.setBounds(3, 184, 21, 21);
		panel_1.add(s9);
		
		JRadioButton s10 = new JRadioButton("");
		s10.setBackground(new Color(255, 255, 255));
		s10.setBounds(3, 220, 21, 21);
		panel_1.add(s10);
		
		JRadioButton s11 = new JRadioButton("");
		s11.setBackground(new Color(255, 255, 255));
		s11.setBounds(3, 256, 21, 21);
		panel_1.add(s11);
		
		JRadioButton s12 = new JRadioButton("");
		s12.setBackground(new Color(255, 255, 255));
		s12.setBounds(3, 294, 21, 21);
		panel_1.add(s12);
		
		JRadioButton s13 = new JRadioButton("");
		s13.setBackground(new Color(255, 255, 255));
		s13.setBounds(3, 331, 21, 21);
		panel_1.add(s13);
		
		JRadioButton s14 = new JRadioButton("");
		s14.setBackground(new Color(255, 255, 255));
		s14.setBounds(3, 368, 21, 21);
		panel_1.add(s14);
		
		JRadioButton s15 = new JRadioButton("");
		s15.setBackground(new Color(255, 255, 255));
		s15.setBounds(68, 80, 21, 21);
		panel_1.add(s15);
		
		JRadioButton s16 = new JRadioButton("");
		s16.setBackground(new Color(255, 255, 255));
		s16.setBounds(68, 113, 21, 21);
		panel_1.add(s16);
		
		JRadioButton s17 = new JRadioButton("");
		s17.setBackground(new Color(255, 255, 255));
		s17.setBounds(68, 149, 21, 21);
		panel_1.add(s17);
		
		JRadioButton s18 = new JRadioButton("");
		s18.setBackground(new Color(255, 255, 255));
		s18.setBounds(68, 184, 21, 21);
		panel_1.add(s18);
		
		JRadioButton s19 = new JRadioButton("");
		s19.setBackground(new Color(255, 255, 255));
		s19.setBounds(68, 220, 21, 21);
		panel_1.add(s19);
		
		JRadioButton s20 = new JRadioButton("");
		s20.setBackground(new Color(255, 255, 255));
		s20.setBounds(68, 256, 21, 21);
		panel_1.add(s20);
		
		JRadioButton s21 = new JRadioButton("");
		s21.setBackground(new Color(255, 255, 255));
		s21.setBounds(68, 294, 21, 21);
		panel_1.add(s21);
		
		JRadioButton s22 = new JRadioButton("");
		s22.setBackground(new Color(255, 255, 255));
		s22.setBounds(68, 331, 21, 21);
		panel_1.add(s22);
		
		JRadioButton s23 = new JRadioButton("");
		s23.setBackground(new Color(255, 255, 255));
		s23.setBounds(68, 368, 21, 21);
		panel_1.add(s23);
		
		JRadioButton s24 = new JRadioButton("");
		s24.setBackground(Color.WHITE);
		s24.setBounds(3, 46, 21, 21);
		panel_1.add(s24);
		
		JRadioButton s1 = new JRadioButton("");
		s1.setBackground(Color.WHITE);
		s1.setBounds(6, 6, 21, 21);
		panel_1.add(s1);
		
		JRadioButton s2 = new JRadioButton("");
		s2.setBackground(Color.WHITE);
		s2.setBounds(68, 6, 21, 21);
		panel_1.add(s2);
		
		JRadioButton s4 = new JRadioButton("");
		s4.setBackground(Color.WHITE);
		s4.setBounds(68, 46, 21, 21);
		panel_1.add(s4);
		
		JRadioButton s6 = new JRadioButton("");
		s6.setBackground(Color.WHITE);
		s6.setBounds(68, 80, 21, 21);
		panel_1.add(s6);
		
		HashMap<String, JRadioButton> rm=new HashMap();
		rm.put("s1", s1);
		rm.put("s2", s2);
		rm.put("s3", s3);
		rm.put("s4", s4);
		rm.put("s6", s6);
		rm.put("s7", s7);
		rm.put("s8", s8);
		rm.put("s9", s9);
		rm.put("s10", s10);
		rm.put("s11", s11);
		rm.put("s12", s12);
		rm.put("s13", s13);
		rm.put("s14", s14);
		rm.put("s15", s15);
		rm.put("s16", s16);
		rm.put("s17", s17);
		rm.put("s18", s18);
		rm.put("s19", s19);
		rm.put("s20", s20);
		rm.put("s21", s21);
		rm.put("s22", s22);
		rm.put("s23", s23);
		rm.put("s24", s24);
		
		JButton book = new JButton("BOOK");
		book.setFont(new Font("SansSerif", Font.BOLD, 16));
		book.setBounds(623, 494, 141, 42);
		panel.add(book);
		book.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				//System.out.println("Nee polaiyaaaa");
				try {
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conn1=DriverManager.getConnection("jdbc:mysql://localhost:3306/PROJ","root","Tamiz@2003");
					Statement stmt1=conn1.createStatement();
					String sql="select * from "+fid+" where type='no'";
					ResultSet res1 = stmt1.executeQuery(sql);
					System.out.println(res1);
					while(res1.next()) {
						String xx = res1.getString(1);
						if(rm.containsKey(xx)) {
							if(rm.get(xx).isSelected()) {
								Statement stmt2=conn1.createStatement();
								String sql1 = "update "+fid+" set type='yes1' where seat='"+xx+"';";
								stmt2.executeUpdate(sql1);
							//	JOptionPane.showMessageDialog(null, "success");
							}
						}
					}
					new Bill(fid).setVisible(true);
				} catch (ClassNotFoundException | SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				

			}
		});
		
		

		try {
			boolean flag=true;
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/PROJ","root","Tamiz@2003");
			Statement stmt=conn.createStatement();
			DatabaseMetaData dbm = conn.getMetaData();
			ResultSet rs = dbm.getTables(null, null, fid, null);
			if(rs.next())
			{
				flag=false;
			}
			
			if(flag)
			{
			String sql2="CREATE TABLE "+fid+"(seat ENUM('s1', 's2', 's3', 's4', 's5', 's6', 's7', 's8', 's9', 's10', 's11', 's12', 's13', 's14', 's15', 's16', 's17', 's18', 's19', 's20', 's21', 's22', 's23', 's24'),type varchar(20) DEFAULT 'no');";
			String sql3="INSERT INTO "+fid+"(seat) SELECT 's1' UNION ALL SELECT 's2' UNION ALL SELECT 's3' UNION ALL SELECT 's4' UNION ALL SELECT 's5' UNION ALL SELECT 's6' UNION ALL SELECT 's7' UNION ALL SELECT 's8' UNION ALL SELECT 's9' UNION ALL SELECT 's10' UNION ALL SELECT 's11' UNION ALL SELECT 's12' UNION ALL SELECT 's13' UNION ALL SELECT 's14' UNION ALL SELECT 's15' UNION ALL SELECT 's16' UNION ALL SELECT 's17' UNION ALL SELECT 's18' UNION ALL SELECT 's19'\r\n UNION ALL SELECT 's20' UNION ALL SELECT 's21' UNION ALL SELECT 's22' UNION ALL SELECT 's23' UNION ALL SELECT 's24';";
			String sql="select * from "+fid+" where type='"+"yes"+"';";
			stmt.executeUpdate(sql2);
			stmt.executeUpdate(sql3);
			ResultSet res1=stmt.executeQuery(sql);
			while(res1.next())
			{
				String var=res1.getString(1);
				if(rm.containsKey(var))
				{
					rm.get(var).setSelected(true);
					rm.get(var).addMouseListener(new MouseAdapter() {
			            @Override
			            public void mouseClicked(MouseEvent e) {
			                rm.get(var).setSelected(true);
			            }
			        });
				}
				
			}
			}
			else
			{
				String sql="select * from "+fid+" where type='"+"yes"+"';";
				ResultSet res1=stmt.executeQuery(sql);
				while(res1.next())
				{
					String var=res1.getString(1);
					if(rm.containsKey(var))
					{
						rm.get(var).setSelected(true);
						rm.get(var).addMouseListener(new MouseAdapter() {
				            @Override
				            public void mouseClicked(MouseEvent e) {
				                rm.get(var).setSelected(true);
				            }
				        });
					}
					
				}
				
			}
		} catch (ClassNotFoundException  | SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}
}












