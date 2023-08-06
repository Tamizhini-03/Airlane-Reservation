package src;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;

public class kaapathu {


	String x,y,z;
	
	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String args[]) {

		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					kaapathu window = new kaapathu("a","a","a");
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
	public kaapathu(String x,String y,String z) {
		this.x = x;
		this.y = y;
		this.z = z;
		frame = new JFrame();
		frame.setBounds(100, 100, 663, 432);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 204, 204));
		panel.setBounds(0, 0, 649, 395);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(255, 255, 255));
		panel_1.setBounds(0, 0, 649, 49);
		panel.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("✈️   AVAILABLE FLIGHTS ");
		lblNewLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
		lblNewLabel.setBounds(10, 0, 230, 49);
		panel_1.add(lblNewLabel);
		
		JLabel date = new JLabel(" ");
		date.setFont(new Font("SansSerif", Font.BOLD, 15));
		date.setBounds(419, 0, 230, 49);
		date.setText(x);
		panel_1.add(date);
		
		JLabel lblNewLabel_1 = new JLabel("New label");
		lblNewLabel_1.setBounds(31, 102, 37, 21);
		panel.add(lblNewLabel_1);
	}


}
