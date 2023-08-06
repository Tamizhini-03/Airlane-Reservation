package src;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;

public class paybill {

	private JFrame frame;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JSpinner spinner;
	private JLabel lblNewLabel;
	private JLabel lblMonth;
	private JLabel lblUnitsConsumed;
	private final JPanel panel_1 = new JPanel();
	private JLabel lblBill;
	private JButton btnNewButton;
	private JButton btnCancel;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					paybill window = new paybill();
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
	public paybill() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 507, 470);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 204, 204));
		panel.setBounds(0, 0, 493, 433);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		textField = new JTextField();
		textField.setBounds(274, 88, 138, 32);
		panel.add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setColumns(10);
		textField_1.setBounds(274, 179, 138, 32);
		panel.add(textField_1);
		
		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(274, 269, 138, 32);
		panel.add(textField_2);
		
		spinner = new JSpinner();
		spinner.setModel(new SpinnerNumberModel(100, 100, 500000, 1));
		spinner.setBounds(307, 143, 85, 26);
		panel.add(spinner);
		
		lblNewLabel = new JLabel("METER NO.");
		lblNewLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
		lblNewLabel.setBounds(84, 97, 80, 13);
		panel.add(lblNewLabel);
		
		lblMonth = new JLabel("MONTH");
		lblMonth.setFont(new Font("SansSerif", Font.BOLD, 14));
		lblMonth.setBounds(104, 186, 53, 13);
		panel.add(lblMonth);
		
		lblUnitsConsumed = new JLabel("UNITS CONSUMED");
		lblUnitsConsumed.setFont(new Font("SansSerif", Font.BOLD, 14));
		lblUnitsConsumed.setBounds(33, 276, 131, 13);
		panel.add(lblUnitsConsumed);
		panel_1.setBackground(new Color(255, 255, 255));
		panel_1.setBounds(0, 0, 493, 39);
		panel.add(panel_1);
		panel_1.setLayout(null);
		
		lblBill = new JLabel("GENERATE ELECTRICITY BILL");
		lblBill.setHorizontalAlignment(SwingConstants.CENTER);
		lblBill.setBounds(106, 0, 272, 39);
		lblBill.setFont(new Font("SansSerif", Font.BOLD, 14));
		panel_1.add(lblBill);
		
		btnNewButton = new JButton("SUBMIT");
		btnNewButton.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnNewButton.setBounds(139, 363, 85, 21);
		panel.add(btnNewButton);
		
		btnCancel = new JButton("CANCEL");
		btnCancel.setFont(new Font("SansSerif", Font.BOLD, 13));
		btnCancel.setBounds(251, 363, 97, 21);
		panel.add(btnCancel);
	}
}
