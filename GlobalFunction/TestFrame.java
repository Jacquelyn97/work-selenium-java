package GlobalFunction;

import java.awt.Component;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;

public class TestFrame extends JFrame {
	
	private static int get = 0;
	private static List<String> selectedNumbers = new ArrayList<>();
	
	public static void main(String[] args) {

		EventQueue.invokeLater(new Runnable(){
			public void run() {
				// initialize jframe form
				TestFrame form = new TestFrame();
				form.setVisible(true);
			}
		});
	}
	
	// constructor
	public TestFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(900, 196);
		setLocationRelativeTo(null);
		setTitle("Component Detail");
		getContentPane().setLayout(null);
		
		// add scroll pane
		JScrollPane scroll = new JScrollPane();
		scroll.setBounds(0,0,889,103);
		getContentPane().add(scroll);
		
		// the table
		final JTable table = new JTable();
		scroll.setViewportView(table);
		
		// the model of our table
		DefaultTableModel model = new DefaultTableModel() {
			public Class<?> getColumnClass(int column){
				switch(column) {
					case 0:
					case 1:
					case 2:
					case 3:
					case 4:
					case 5:
					case 6:
						return String.class;
					default:
						return String.class;
				}
			}
		};
		
		// assign the model to table
		table.setModel(model);
		
		// the column
		model.addColumn("Test Component");
		model.addColumn("Due Date");
		model.addColumn("Rep Limit");
		model.addColumn("Test Spec");
		model.addColumn("Result");
		model.addColumn("Unit");
		model.addColumn("Rep");
		
		// the row
		model.addRow(new Object[0]);
		model.setValueAt("Oil and Grease", 0, 0);
		model.setValueAt("2024-01-12", 0, 1);
		model.setValueAt("Min=0, Max=1000", 0, 2);
		model.setValueAt("Min=0, Max=1000", 0, 3);
		model.setValueAt("mg/kg", 0, 5);
		model.setValueAt("1", 0, 6);
			
		model.addRow(new Object[0]);
		model.setValueAt("Calorific value", 1, 0);
		model.setValueAt("2024-01-12", 1, 1);
		model.setValueAt("", 1, 2);
		model.setValueAt("Test Spec=", 1, 3);
		model.setValueAt("MJ/kg", 1, 5);
		model.setValueAt("1", 1, 6);
			
		model.addRow(new Object[0]);
		model.setValueAt("Total Solids(105°C)", 2, 0);
		model.setValueAt("2024-01-12", 2, 1);
		model.setValueAt("", 2, 2);
		model.setValueAt("Test Spec=", 2, 3);
		model.setValueAt("%", 2, 5);
		model.setValueAt("1", 2, 6);
		
		model.addRow(new Object[0]);
		model.setValueAt("Cadmium", 3, 0);
		model.setValueAt("2024-01-12", 3, 1);
		model.setValueAt("Min=0, Max=1", 3, 2);
		model.setValueAt("Min=0, Max=1", 3, 3);
		model.setValueAt("mg/l", 3, 5);
		model.setValueAt("1", 3, 6);
		
		model.addRow(new Object[0]);
		model.setValueAt("Chloride", 4, 0);
		model.setValueAt("2024-01-12", 4, 1);
		model.setValueAt("Min=0, Max=5", 4, 2);
		model.setValueAt("Min=0, Max=5", 4, 3);
		model.setValueAt("mg/l", 4, 5);
		model.setValueAt("1", 4, 6);
		
		// Add Result column with JTextField editor
        TableColumn resultColumn = table.getColumnModel().getColumn(4);
        resultColumn.setCellRenderer(new MyTextFieldRenderer());
        resultColumn.setCellEditor(new MyTextFieldEditor(new JTextField()));
		
		// obtain selected row
		JButton submitButton = new JButton("Submit");
		
		submitButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent arg0) {
		        for (int i = 0; i < table.getRowCount(); i++) {
		            Object resultObj = table.getValueAt(i, 4); // Assuming "Result" column is at index 4
		            Object unitObj = table.getValueAt(i, 5);  // Assuming "Unit" column is at index 5

		            // Check for null values before calling toString()
		            String result = (resultObj != null) ? resultObj.toString() : "";
		            String unit = (unitObj != null) ? unitObj.toString() : "";
		            System.out.println(i + 1 + " row: " + result + " " + unit);
		        }
		        dispose();
		    }
		});
		
		// add button to form
		submitButton.setBounds(760,118,100,25);
		getContentPane().add(submitButton);
	}
	
	public List<String> getSelectedNumbers(){
		return selectedNumbers;
	}
	
	public int getTableClose(){
		return get;
	}
	
	class MyTextFieldRenderer extends JTextField implements TableCellRenderer {
	    @Override
	    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
	            boolean hasFocus, int row, int column) {
	        this.setText((String) value);
	        return this;
	    }
	}

	class MyTextFieldEditor extends AbstractCellEditor implements TableCellEditor {
	    private JTextField textField;

	    public MyTextFieldEditor(JTextField textField) {
	        this.textField = textField;
	    }

	    @Override
	    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row,
	            int column) {
	        textField.setText((String) value);
	        return textField;
	    }

	    @Override
	    public Object getCellEditorValue() {
	        return textField.getText();
	    }
	}
	
}