package src;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.sql.Timestamp;
import java.awt.event.ActionEvent;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import java.util.Date;
import java.util.Calendar;
import com.toedter.calendar.JDateChooser;
import javax.swing.ImageIcon;
import javax.swing.JList;
import java.text.*;
public class Dashy {

	private JFrame frame;
	private JTextField o;
	private JTextField d;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Dashy window = new Dashy();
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
	public Dashy() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	String date,date2;
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 603, 399);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 204, 204));
		panel.setBounds(0, 0, 826, 406);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(31, 87, 532, 181);
		panel.add(panel_1);
		panel_1.setLayout(null);
		
		o = new JTextField();
		o.setFont(new Font("SansSerif", Font.PLAIN, 10));
		o.setHorizontalAlignment(SwingConstants.LEFT);
		o.setText("Origin");
		o.setBounds(28, 72, 178, 27);
		panel_1.add(o);
		o.setColumns(10);
		o.addFocusListener(new FocusListener(){
	        @Override
	        public void focusGained(FocusEvent e){
	            o.setText("");
	 
	        }

			@Override
			public void focusLost(FocusEvent e) {
				// TODO Auto-generated method stub
				
			}});
		
		d = new JTextField();
		d.setText("Destination");
		d.setHorizontalAlignment(SwingConstants.LEFT);
		d.setFont(new Font("SansSerif", Font.PLAIN, 10));
		d.setColumns(10);
		d.setBounds(28, 111, 178, 27);
		panel_1.add(d);
		d.addFocusListener(new FocusListener(){
	        @Override
	        public void focusGained(FocusEvent e){
	            d.setText("");
	        }

			@Override
			public void focusLost(FocusEvent e) {
				// TODO Auto-generated method stub
				
			}
	    });

		JLabel lblDeparture = new JLabel("Departure:");
		lblDeparture.setHorizontalAlignment(SwingConstants.CENTER);
		lblDeparture.setFont(new Font("SansSerif", Font.BOLD, 14));
		lblDeparture.setBounds(270, 70, 83, 27);
		panel_1.add(lblDeparture);
		JDateChooser dateChooser = new JDateChooser();
		dateChooser.setBounds(363, 72, 121, 27);
		panel_1.add(dateChooser);
		
		JButton btnNewButton_1 = new JButton("Search Flights");
		btnNewButton_1.setBackground(Color.WHITE);
		btnNewButton_1.setFont(new Font("SansSerif", Font.BOLD, 14));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
				String x = d.getText();
				String y = o.getText();
				date = sdf.format(dateChooser.getDate());
				System.out.println(date);
				
				new home1(date,x,y).setVisible(true);
				System.out.println(y);
				frame.dispose();
				
			}
		});
		btnNewButton_1.setBounds(270, 111, 212, 27);
		panel_1.add(btnNewButton_1);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(255, 153, 153));
		panel_2.setForeground(new Color(255, 204, 255));
		panel_2.setBounds(0, 0, 764, 29);
		panel_1.add(panel_2);
		panel_2.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("FLIGHTS");
		lblNewLabel_1.setBounds(0, 0, 133, 29);
		panel_2.add(lblNewLabel_1);
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setFont(new Font("SansSerif", Font.BOLD | Font.ITALIC, 14));
		lblNewLabel_1.setBackground(new Color(255, 204, 255));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		
		
		
	
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(null);
		lblNewLabel_2.setBounds(10, 10, 806, 286);
		panel.add(lblNewLabel_2);
		
		
		dateChooser.getCalendarButton().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
	}
}
