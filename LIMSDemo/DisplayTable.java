package LIMSDemo;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DisplayTable extends JFrame {
	
	private static int get = 0;
	private static int selectedRow = 0;
	private static int selectedNumbers = 0;
	
	public static void main(String[] args) {

		EventQueue.invokeLater(new Runnable(){
			public void run() {
				// initialize jframe form
				DisplayTable form = new DisplayTable();
				form.setVisible(true);
			}
		});
	}
	
	// constructor
	public DisplayTable() {
		get = 0;
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(700, 180);
		setLocationRelativeTo(null);
		setTitle("Selection");
		getContentPane().setLayout(null);
		
		// add scroll pane
		JScrollPane scroll = new JScrollPane();
		scroll.setBounds(0,0,701,71);
		getContentPane().add(scroll);
		
		Model lims = new Model();
		List<String> limsColumn1 = lims.getColumn1();
		List<String> limsColumn2 = lims.getColumn2();
		List<String> limsColumn3 = lims.getColumn3();
		List<String> limsColumn4 = lims.getColumn4();
		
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
		model.addColumn("Batch ID");
		model.addColumn("Sample ID");
		model.addColumn("Sample Description");
		model.addColumn("WGName");
		
		// the row
		// Gets the maximum number of rows in the four columns to ensure that rows are added appropriately in the loop
		int rowCount = Math.max(limsColumn1.size(), Math.max(limsColumn2.size(), Math.max(limsColumn3.size(), limsColumn4.size())));

		for (int i = 0; i < rowCount; i++) {
		    model.addRow(new Object[0]);
		    model.setValueAt(false, i, 0);
		    
		    if (i < limsColumn1.size()) {
		        model.setValueAt(limsColumn1.get(i), i, 1);
		    }
		    if (i < limsColumn2.size()) {
		        model.setValueAt(limsColumn2.get(i), i, 2);
		    }
		    if (i < limsColumn3.size()) {
		        model.setValueAt(limsColumn3.get(i), i, 3);
		    }
		    if (i < limsColumn4.size()) {
		        model.setValueAt(limsColumn4.get(i), i, 4);
		    }
		}
		
//		model.addRow(new Object[0]);
//		model.setValueAt(false, 0, 0);
//		model.setValueAt("No Test", 0, 1);
//		model.setValueAt("No Test(NA)", 0, 2);
//		model.setValueAt("--", 0, 3);
//		model.setValueAt("NA", 0, 4);
		
		// obtain selected row
		JButton submitButton = new JButton("Submit");
		
		submitButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
				int count = 0;
				// get selected row
				for (int i = 0; i < table.getRowCount(); i++) {
					Boolean checked = Boolean.valueOf(table.getValueAt(i, 0).toString());
					String bth = table.getValueAt(i, 1).toString();
					String spl = table.getValueAt(i, 2).toString();
					String splDes = table.getValueAt(i, 3).toString();
					String wg = table.getValueAt(i, 4).toString();
					
					// display
//					if (checked) {
//						String text = "Batch ID: " + bth + "\nSample ID: " + spl + "\nSample Description: " + splDes + "\nWGName: " + wg;
//						selectedNumbers.add(Integer.toString(count));
//						JOptionPane.showMessageDialog(null, text);
//					}
					if (checked) {
						count++;
						selectedRow = i;
						selectedNumbers = i+1;
					}
//					count++;
				}
				if (count == 1) {
					String bth = table.getValueAt(selectedRow, 1).toString();
					String spl = table.getValueAt(selectedRow, 2).toString();
					String splDes = table.getValueAt(selectedRow, 3).toString();
					String wg = table.getValueAt(selectedRow, 4).toString();
					
					String text = "Batch ID: " + bth + "\nSample ID: " + spl + "\nSample Description: " + splDes + "\nWGName: " + wg;
//					selectedNumbers.add(Integer.toString(count));
					JOptionPane.showMessageDialog(null, text);
					
					dispose();
					get = 99;
					System.out.println("Selected Row: " + selectedNumbers);
				}else if (count == 0) {
					JOptionPane.showMessageDialog(null, "Please select one option.",
                            "Warning", JOptionPane.WARNING_MESSAGE);
				}else {
					JOptionPane.showMessageDialog(null, "Please select only one option.",
                            "Warning", JOptionPane.WARNING_MESSAGE);
					
				}
			}
		});
		
		// add button to form
		submitButton.setBounds(560,100,100,25);
		getContentPane().add(submitButton);
	}
	
	public int getSelectedNumbers(){
		return selectedNumbers;
	}
	
	public int getTableClose(){
		return get;
	}
	
}