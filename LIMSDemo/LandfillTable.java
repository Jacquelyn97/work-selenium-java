package LIMSDemo;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class LandfillTable extends JFrame {
	
	private static int get = 0;
	private static List<String> selectedNumbers = new ArrayList<>();
	
	public static void main(String[] args) {
		
		EventQueue.invokeLater(new Runnable(){
			public void run() {
				// initialize jframe form
				LandfillTable form = new LandfillTable();
				form.setVisible(true);
			}
		});
		
	}
	
	// constructor
	public LandfillTable() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(700, 440);
		setLocationRelativeTo(null);
		setTitle("Select User Group Channel");
		getContentPane().setLayout(null);
		
		// add scroll pane
		JScrollPane scroll = new JScrollPane();
		scroll.setBounds(0,0,701,344);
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
		model.setValueAt("ICP", 2, 1);
		model.setValueAt("Silver(Ag)", 2, 2);
		model.setValueAt("USEPA SW846 6010D", 2, 3);
		model.setValueAt("mg/l", 2, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 3, 0);
		model.setValueAt("ICP", 3, 1);
		model.setValueAt("Arsenic(As)", 3, 2);
		model.setValueAt("USEPA SW846 6010D", 3, 3);
		model.setValueAt("mg/l", 3, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 4, 0);
		model.setValueAt("ICP", 4, 1);
		model.setValueAt("Copper(Cu)", 4, 2);
		model.setValueAt("USEPA SW846 6010D", 4, 3);
		model.setValueAt("mg/l", 4, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 5, 0);
		model.setValueAt("ICP", 5, 1);
		model.setValueAt("Boron(B)", 5, 2);
		model.setValueAt("USEPA SW846 6010D", 5, 3);
		model.setValueAt("mg/l", 5, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 6, 0);
		model.setValueAt("ICP", 6, 1);
		model.setValueAt("Lead(Pb)", 6, 2);
		model.setValueAt("USEPA SW846 6010D", 6, 3);
		model.setValueAt("mg/l", 6, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 7, 0);
		model.setValueAt("TCLP", 7, 1);
		model.setValueAt("pH of slurry after TCLP extraction (pH-E)", 7, 2);
		model.setValueAt("USEPA 1311", 7, 3);
		model.setValueAt("--", 7, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 8, 0);
		model.setValueAt("ICP", 8, 1);
		model.setValueAt("Zinc(Zn)", 8, 2);
		model.setValueAt("USEPA SW846 6010D", 8, 3);
		model.setValueAt("mg/l", 8, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 9, 0);
		model.setValueAt("ICP", 9, 1);
		model.setValueAt("Barium(Ba)", 9, 2);
		model.setValueAt("USEPA SW846 6010D", 9, 3);
		model.setValueAt("mg/l", 9, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 10, 0);
		model.setValueAt("Total Solids (105 °C)", 10, 1);
		model.setValueAt("Total Solids (105 °C)(TS)", 10, 2);
		model.setValueAt("APHA 2540G", 10, 3);
		model.setValueAt("%", 10, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 11, 0);
		model.setValueAt("ICP", 11, 1);
		model.setValueAt("Selenium(Se)", 11, 2);
		model.setValueAt("USEPA SW846 6010D", 11, 3);
		model.setValueAt("mg/l", 11, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 12, 0);
		model.setValueAt("ICP", 12, 1);
		model.setValueAt("Tin(Sn)", 12, 2);
		model.setValueAt("USEPA SW846 6010D", 12, 3);
		model.setValueAt("mg/l", 12, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 13, 0);
		model.setValueAt("ICP", 13, 1);
		model.setValueAt("Nickel(Ni)", 13, 2);
		model.setValueAt("USEPA SW846 6010D", 13, 3);
		model.setValueAt("mg/l", 13, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 14, 0);
		model.setValueAt("ICP", 14, 1);
		model.setValueAt("Cadmium(Cd)", 14, 2);
		model.setValueAt("USEPA SW846 6010D", 14, 3);
		model.setValueAt("mg/l", 14, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 15, 0);
		model.setValueAt("Cyanide", 15, 1);
		model.setValueAt("Cyanide (CN-)", 15, 2);
		model.setValueAt("APHA 4500-CN E", 15, 3);
		model.setValueAt("mg/kg", 15, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 16, 0);
		model.setValueAt("ICP", 16, 1);
		model.setValueAt("Chromium(Cr)", 16, 2);
		model.setValueAt("USEPA SW846 6010D", 16, 3);
		model.setValueAt("mg/l", 16, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 17, 0);
		model.setValueAt("Digestion", 17, 1);
		model.setValueAt("Digestion(Digestion)", 17, 2);
		model.setValueAt("APHA 3030E", 17, 3);
		model.setValueAt("--", 17, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 18, 0);
		model.setValueAt("TCLP", 18, 1);
		model.setValueAt("pH of slurry before TCLP extraction(pH-S)", 18, 2);
		model.setValueAt("USEPA 1311", 18, 3);
		model.setValueAt("--", 18, 4);
		
		model.addRow(new Object[0]);
		model.setValueAt(false, 19, 0);
		model.setValueAt("ICP", 19, 1);
		model.setValueAt("ICP - Mercury(Hg)", 19, 2);
		model.setValueAt("USEPA SW846 6010D", 19, 3);
		model.setValueAt("mg/l", 19, 4);
		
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
		notify.setBounds(30,361,370,25);
		notify.setFont(new Font("Arial", Font.PLAIN, 12));
		getContentPane().add(notify);
		
		// add button to form
		submitButton.setBounds(560,360,100,25);
		getContentPane().add(submitButton);
	}
	
	public List<String> getSelectedNumbers(){
		return selectedNumbers;
	}
	
	public int getTableClose(){
		return get;
	}
	
}