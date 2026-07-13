package LIMSDemo;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SolidificationTable extends JFrame {
	
	private static int get = 0;
	private static List<String> selectedNumbers = new ArrayList<>();
	
	public static void main(String[] args) {
		
		EventQueue.invokeLater(new Runnable(){
			public void run() {
				// initialize jframe form
				SolidificationTable form = new SolidificationTable();
				form.setVisible(true);
			}
		});
		
	}
	
	// constructor
	public SolidificationTable() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(700, 508);
		setLocationRelativeTo(null);
		setTitle("Select User Group Channel");
		getContentPane().setLayout(null);
		
		// add scroll pane
		JScrollPane scroll = new JScrollPane();
		scroll.setBounds(0,0,701,407);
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
		model.setValueAt("In-House Test Method (adapted from APHA 5520E)", 1, 3);
		model.setValueAt("mg/kg", 1, 4);
			
		model.addRow(new Object[0]);
		model.setValueAt(false, 2, 0);
		model.setValueAt("Calorific value", 2, 1);
		model.setValueAt("Calorific value(CV))", 2, 2);
		model.setValueAt("ASTM D240", 2, 3);
		model.setValueAt("MJ/kg", 2, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 3, 0);
		model.setValueAt("ICP", 3, 1);
		model.setValueAt("Silver(Ag)", 3, 2);
		model.setValueAt("USEPA SW 846 6010 B", 3, 3);
		model.setValueAt("mg/l", 3, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 4, 0);
		model.setValueAt("ICP", 4, 1);
		model.setValueAt("Arsenic(As)", 4, 2);
		model.setValueAt("USEPA SW846 6010D", 4, 3);
		model.setValueAt("mg/l", 4, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 5, 0);
		model.setValueAt("ICP", 5, 1);
		model.setValueAt("Copper(Cu)", 5, 2);
		model.setValueAt("USEPA SW846 6010D", 5, 3);
		model.setValueAt("mg/l", 5, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 6, 0);
		model.setValueAt("ICP", 6, 1);
		model.setValueAt("Boron(B)", 6, 2);
		model.setValueAt("USEPA SW846 6010D", 6, 3);
		model.setValueAt("mg/l", 6, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 7, 0);
		model.setValueAt("ICP", 7, 1);
		model.setValueAt("Lead(Pb)", 7, 2);
		model.setValueAt("USEPA SW846 6010D", 7, 3);
		model.setValueAt("mg/l", 7, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 8, 0);
		model.setValueAt("pH Value", 8, 1);
		model.setValueAt("pH Value (pH)", 8, 2);
		model.setValueAt("APHA 4500-H B", 8, 3);
		model.setValueAt("--", 8, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 9, 0);
		model.setValueAt("TCLP", 9, 1);
		model.setValueAt("pH of slurry after TCLP extraction (pH-E)", 9, 2);
		model.setValueAt("USEPA 1311", 9, 3);
		model.setValueAt("--", 9, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 10, 0);
		model.setValueAt("ICP", 10, 1);
		model.setValueAt("Zinc(Zn)", 10, 2);
		model.setValueAt("USEPA SW846 6010D", 10, 3);
		model.setValueAt("mg/l", 10, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 11, 0);
		model.setValueAt("ICP", 11, 1);
		model.setValueAt("Barium(Ba)", 11, 2);
		model.setValueAt("USEPA SW 846 6010 B", 11, 3);
		model.setValueAt("mg/l", 11, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 12, 0);
		model.setValueAt("Viscosity", 12, 1);
		model.setValueAt("Viscosity(VIS)", 12, 2);
		model.setValueAt("ASTM D2196", 12, 3);
		model.setValueAt("cP / mPa×s", 12, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 13, 0);
		model.setValueAt("Total Solids (105 °C)", 13, 1);
		model.setValueAt("Total Solids (105 °C)(TS)", 13, 2);
		model.setValueAt("APHA 2540G", 13, 3);
		model.setValueAt("%", 13, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 14, 0);
		model.setValueAt("ICP", 14, 1);
		model.setValueAt("Selenium(Se)", 14, 2);
		model.setValueAt("USEPA SW 846 6010 B", 14, 3);
		model.setValueAt("mg/l", 14, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 15, 0);
		model.setValueAt("ICP", 15, 1);
		model.setValueAt("Nickel(Ni)", 15, 2);
		model.setValueAt("USEPA SW846 6010D", 15, 3);
		model.setValueAt("mg/l", 15, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 16, 0);
		model.setValueAt("ICP", 16, 1);
		model.setValueAt("Cadmium(Cd)", 16, 2);
		model.setValueAt("USEPA SW846 6010D", 16, 3);
		model.setValueAt("mg/l", 16, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 17, 0);
		model.setValueAt("Chloride ", 17, 1);
		model.setValueAt("Chloride (Cl-)", 17, 2);
		model.setValueAt("In-House Test Method (adapted from ASTM E776)", 17, 3);
		model.setValueAt("mg/l", 17, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 18, 0);
		model.setValueAt("Cyanide", 18, 1);
		model.setValueAt("Cyanide (CN-)", 18, 2);
		model.setValueAt("In-House Test Method based on Hach Method 8027", 18, 3);
		model.setValueAt("mg/kg", 18, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 19, 0);
		model.setValueAt("ICP", 19, 1);
		model.setValueAt("Chromium(Cr)", 19, 2);
		model.setValueAt("USEPA SW846 6010D", 19, 3);
		model.setValueAt("mg/l", 19, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 20, 0);
		model.setValueAt("Chromium Hexavalent", 20, 1);
		model.setValueAt("Chromium Hexavalent(Cr6+)", 20, 2);
		model.setValueAt("In-House Test Method based on Hach Method 8023", 20, 3);
		model.setValueAt("mg/l", 20, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 21, 0);
		model.setValueAt("Digestion", 21, 1);
		model.setValueAt("Digestion(Digestion)", 21, 2);
		model.setValueAt("APHA 3030E", 21, 3);
		model.setValueAt("--", 21, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 22, 0);
		model.setValueAt("TCLP", 22, 1);
		model.setValueAt("pH of slurry before TCLP extraction(pH-S)", 22, 2);
		model.setValueAt("USEPA 1311", 22, 3);
		model.setValueAt("--", 22, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 23, 0);
		model.setValueAt("ICP", 23, 1);
		model.setValueAt("ICP - Mercury(Hg)", 23, 2);
		model.setValueAt("USEPA 7473", 23, 3);
		model.setValueAt("mg/l", 23, 4);
		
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
		notify.setBounds(30,427,370,25);
		notify.setFont(new Font("Arial", Font.PLAIN, 12));
		getContentPane().add(notify);
		
		// add button to form
		submitButton.setBounds(560,426,100,25);
		getContentPane().add(submitButton);
	}
	
	public List<String> getSelectedNumbers(){
		return selectedNumbers;
	}
	
	public int getTableClose(){
		return get;
	}
	
}