package GlobalFunction;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Scanner;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.*;

import GlobalFunction.Comparing;
import GlobalFunction.LoginPage;
import GlobalFunction.ScannerInput;
import GlobalFunction.WebElementList;
import GlobalFunction.Webdriver;

public class Testing {
	
	static String CNno = "";
	static String sampleID = "";
	
	@Test
	public void editSchedule() throws InterruptedException, IOException {
		
		JFrame frame = new JFrame("CN No Not Found");
		JLabel label = new JLabel("Enter Sample ID: ");
		JLabel notice = new JLabel("**Notice: Alphabetical sensitivity**");
		JTextField textField = new JTextField(20);
		
		JButton confirmButton = new JButton("Confirm");
        JButton cancelButton = new JButton("Cancel");
        
        label.setBounds(75,8,110,30);
        notice.setBounds(50,27,170,30);
        notice.setFont(new Font("Arial", Font.PLAIN, 10));
        textField.setBounds(20,60,213,22);
        confirmButton.setBounds(35,90,83,23);
        cancelButton.setBounds(135,90,83,23);

        confirmButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	sampleID = textField.getText();
                System.out.println("Output: " + sampleID);
                System.out.println("Confirmed");
                frame.dispose();
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("Cancelled");
                frame.dispose();
            }
        });

        frame.add(label);
        frame.add(notice);
        frame.add(textField);
        frame.add(confirmButton);
        frame.add(cancelButton);
        frame.setSize(265, 168);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        
        while (frame.isVisible()) {
            Thread.sleep(100);
        }
		
        System.out.println("The End");
        
		
	}

}
