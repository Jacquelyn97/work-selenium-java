package LIMSDemo;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class IncinerationTable extends JFrame {
	
	private static int get = 0;
	private static List<String> selectedNumbers = new ArrayList<>();
	
	public static void main(String[] args) {
		
		EventQueue.invokeLater(new Runnable(){
			public void run() {
				// initialize jframe form
				IncinerationTable form = new IncinerationTable();
				form.setVisible(true);
			}
		});
		
	}
	
	// constructor
	public IncinerationTable() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(700, 300);
		setLocationRelativeTo(null);
		setTitle("Select User Group Channel");
		getContentPane().setLayout(null);
		
		// add scroll pane
		JScrollPane scroll = new JScrollPane();
		scroll.setBounds(0,0,701,200);
		getContentPane().add(scroll);
		
		// the table
		final JTable table = new JTable();
		scroll.setViewportView(table);
		
		// the model of our table
		DefaultTableModel model = new DefaultTableModel() {
			public Class<?> getColumnClass(int column){
				switch(column) {
					case 0:
						return Boolean.class;
					case 1:
						return String.class;
					case 2:
						return String.class;
					case 3:
						return String.class;
					case 4:
						return String.class;
					default:
						return String.class;
				}
			}
		};
		
		// assign the model to table
		table.setModel(model);
		
		// the column
		model.addColumn("Select");
		model.addColumn("User Group");
		model.addColumn("Component");
		model.addColumn("Method");
		model.addColumn("Unit");
		
		// the row
		model.addRow(new Object[0]);
		model.setValueAt(false, 0, 0);
		model.setValueAt("Total Organic Carbon", 0, 1);
		model.setValueAt("Total Organic Carbon(TOC)", 0, 2);
		model.setValueAt("In-House Test Method", 0, 3);
		model.setValueAt("%", 0, 4);
			
		model.addRow(new Object[0]);
		model.setValueAt(false, 1, 0);
		model.setValueAt("Oil and Grease", 1, 1);
		model.setValueAt("Oil and Grease(O&G)", 1, 2);
		model.setValueAt("APHA 5520B", 1, 3);
		model.setValueAt("mg/kg", 1, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 2, 0);
		model.setValueAt("Calorific value", 2, 1);
		model.setValueAt("Calorific value(CV)", 2, 2);
		model.setValueAt("ASTM D240", 2, 3);
		model.setValueAt("MJ/kg", 2, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 3, 0);
		model.setValueAt("Sulfur", 3, 1);
		model.setValueAt("Sulfur(S)", 3, 2);
		model.setValueAt("In-House Test Method", 3, 3);
		model.setValueAt("%", 3, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 4, 0);
		model.setValueAt("Flash Point", 4, 1);
		model.setValueAt("Flash Point(FP)", 4, 2);
		model.setValueAt("ASTM D93", 4, 3);
		model.setValueAt("°C", 4, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 5, 0);
		model.setValueAt("pH Value", 5, 1);
		model.setValueAt("pH Value (pH)", 5, 2);
		model.setValueAt("APHA 4500-H B", 5, 3);
		model.setValueAt("--", 5, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 6, 0);
		model.setValueAt("Mercury", 6, 1);
		model.setValueAt("Mercury(Hg)", 6, 2);
		model.setValueAt("APHA 3500-Hg B", 6, 3);
		model.setValueAt("mg/kg", 6, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 7, 0);
		model.setValueAt("Viscosity", 7, 1);
		model.setValueAt("Viscosity(VIS)", 7, 2);
		model.setValueAt("ASTM D2196", 7, 3);
		model.setValueAt("cP / mPa×s", 7, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 8, 0);
		model.setValueAt("Chloride", 8, 1);
		model.setValueAt("Chloride(Cl-)", 8, 2);
		model.setValueAt("In-House Test Method (adapted from ASTM E776)", 8, 3);
		model.setValueAt("%", 8, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 9, 0);
		model.setValueAt("Cyanide", 9, 1);
		model.setValueAt("Cyanide (CN-)", 9, 2);
		model.setValueAt("In-House Test Method based on Hach Method 8027", 9, 3);
		model.setValueAt("mg/kg", 9, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 10, 0);
		model.setValueAt("Polymerisation Reaction", 10, 1);
		model.setValueAt("Polymerisation Reaction (POLY)", 10, 2);
		model.setValueAt("In-House Test Method", 10, 3);
		model.setValueAt("(YES/NO)", 10, 4);
		
		// obtain selected row
		JButton submitButton = new JButton("Submit");
		JLabel notify = new JLabel("**Notify: Tapped ones will be canceled, untapped ones will be tapped");
		
		submitButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				selectedNumbers.clear();
				int count = 1;
				// get selected row
				for (int i = 0; i < table.getRowCount(); i++) {
					Boolean checked = Boolean.valueOf(table.getValueAt(i, 0).toString());
					String grp = table.getValueAt(i, 1).toString();
					String cpn = table.getValueAt(i, 2).toString();
					String mtd = table.getValueAt(i, 3).toString();
					String unit = table.getValueAt(i, 4).toString();
					
					// display
					if (checked) {
						String text = "Group: " + grp + "\nComponent: " + cpn + "\nMethod: " + mtd + "\nUnit: " + unit;
						selectedNumbers.add(Integer.toString(count));
						JOptionPane.showMessageDialog(null, text);
					}
					count++;
				}
				dispose();
				get = 99;
			}
		});
		
		// add notify to form
		notify.setBounds(30,220,370,25);
		notify.setFont(new Font("Arial", Font.PLAIN, 12));
		getContentPane().add(notify);
		
		// add button to form
		submitButton.setBounds(560,219,100,25);
		getContentPane().add(submitButton);
	}
	
	public List<String> getSelectedNumbers(){
		return selectedNumbers;
	}
	
	public int getTableClose(){
		return get;
	}
	
}