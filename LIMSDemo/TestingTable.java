package LIMSDemo;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TestingTable extends JFrame {
	
	private static int get = 0;
	private static List<String> selectedNumbers = new ArrayList<>();
	
	public static void main(String[] args) {
		
		EventQueue.invokeLater(new Runnable(){
			public void run() {
				// initialize jframe form
				TestingTable form = new TestingTable();
				form.setVisible(true);
			}
		});
		
	}
	
	// constructor
	public TestingTable() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(700, 180);
		setLocationRelativeTo(null);
		setTitle("Select User Group Channel");
		getContentPane().setLayout(null);
		
		// add scroll pane
		JScrollPane scroll = new JScrollPane();
		scroll.setBounds(0,0,701,40);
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
		model.setValueAt("No Test", 0, 1);
		model.setValueAt("No Test(NA)", 0, 2);
		model.setValueAt("--", 0, 3);
		model.setValueAt("NA", 0, 4);
		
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
		notify.setBounds(30,101,370,25);
		notify.setFont(new Font("Arial", Font.PLAIN, 12));
		getContentPane().add(notify);
		
		// add button to form
		submitButton.setBounds(560,100,100,25);
		getContentPane().add(submitButton);
	}
	
	public List<String> getSelectedNumbers(){
		return selectedNumbers;
	}
	
	public int getTableClose(){
		return get;
	}
	
}