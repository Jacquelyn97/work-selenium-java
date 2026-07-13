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
//		File src = new File("C:\\Users\\File\\Name");
//		FileInputStream objfile = new FileInputStream(src);
//		Properties obj = new Properties();
//		obj.load(objfile);
//		
//		Webdriver webDriverInstance = new Webdriver();
//		LoginPage lp = new LoginPage();
//		MySetting myS = new MySetting();
//		WebDriver driver = webDriverInstance.getWebdriver();
//		Scanner input = new Scanner(System.in);
//		String email = obj.getProperty("swms.login.email2.xpath");
//		String pwd = obj.getProperty("swms.login.password.xpath");
//		
//		// Get method (the URL is the test environment URL)
//		driver.get(obj.getProperty("swms.login.url.xpath"));
//		driver.get("https://link/");
//		WebElement element = driver.findElement(By.xpath("//div[@class='col-socials']/ul/li[1]/a"));
//		Actions actions = new Actions(driver);
//        actions.moveToElement(element);
//        actions.sendKeys(Keys.ARROW_DOWN).perform();
//        Thread.sleep(1500);
//        try {
//            Thread.sleep(2000);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//        element.click();
//		lp.login(driver, email, pwd);
//		
//		// Setting
//		String divPath = obj.getProperty("swms.windows.mySettingError.xpath");
//		String resultPath = obj.getProperty("swms.text.mySettingError.xpath");
//		myS.setting(driver, input, divPath, resultPath);
//        
//		System.out.println("Successful");
//		Thread.sleep(3000);
//		driver.quit();	
		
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
        
//		String text = "ht65e23bg89y34y5gvhb";
//		int countLength = text.length();
//		System.out.println("Length: " + countLength);
		
	}

}
