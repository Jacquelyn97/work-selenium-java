package GlobalFunction;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MySetting {
	
	public void setting(WebDriver driver, Scanner input, String divPath, String resultPath) throws InterruptedException, IOException{
		
		File src = new File(System.getProperty("locators.file", "config/locators.properties"));
		FileInputStream objfile = new FileInputStream(src);
		Properties obj = new Properties();
		obj.load(objfile);
		boolean a = true;
		
		while (a) {
			driver.findElement(By.xpath(obj.getProperty("setting.panel.username.xpath"))).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath(obj.getProperty("setting.panel.mysetting.xpath"))).click();
			Thread.sleep(1000);
			
			System.out.print("Enter the email: ");
			String email = input.nextLine().trim();
			System.out.println("Email Address: " + email);
			Thread.sleep(1000);
			
			WebElement email_add = driver.findElement(By.id("EmailAddress"));
			email_add.clear();
			Thread.sleep(1000);
			email_add.sendKeys(email);
			
			// Check Name
			while (true) {
				try {
					WebElement name = driver.findElement(By.id("Name"));
					String nameBlank = name.getAttribute("value");
					System.out.println("Output: " + nameBlank);
					
					if (nameBlank.equals("")) {
						System.out.println("The name is empty. Name Required!");
						System.out.print("Please enter a name: ");
						String giveName = input.nextLine().trim();
						Thread.sleep(1000);
						name.sendKeys(giveName);
						break;
					}else {
						System.out.println("Check Name: Success");
						break;
					}
				}catch (Exception e) {
					// ignore
				}
			}
			Thread.sleep(1000);
			
			// Check Surname
			while (true) {
				try {
					WebElement surname = driver.findElement(By.id("Surname"));
					String surnameBlank = surname.getAttribute("value");
					System.out.println("Output: " + surnameBlank);
					
					if (surnameBlank.equals("")) {
						System.out.println("The surname is empty. Surname Required!");
						System.out.print("Please enter a surname: ");
						String giveSurname = input.nextLine().trim();
						Thread.sleep(1000);
						surname.sendKeys(giveSurname);
						break;
					}else {
						System.out.println("Check Surname: Success");
						break;
					}
				}catch (Exception e) {
					// ignore
				}
			}
			Thread.sleep(1000);
			
			int condition = 0;
			// Save Session
			driver.findElement(By.xpath(obj.getProperty("setting.button.save.xpath"))).click();
			try {
				WebDriverWait wait = new WebDriverWait(driver, 20);
				Thread.sleep(1500);
//				WebElement div = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(divPath)));
				WebElement result = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(resultPath)));
				Thread.sleep(1500);
				if (result.isDisplayed()) {
					System.out.println("Error: " + result.getText());
					Thread.sleep(3000);
					driver.findElement(By.xpath(obj.getProperty("setting.button.ok.xpath"))).click();
					driver.findElement(By.xpath(obj.getProperty("setting.button.cancel.xpath"))).click();
					condition = 1;
				}else {
					System.out.println("Saved Successful");
				}
			}catch (Exception e) {
				System.out.println("Something wrong...");
				System.exit(0);
			}
			
			if (condition == 1) {
				System.out.print("Continue change setting? [Yes/No]");
				char res = input.next().toUpperCase().charAt(0);
				if (res == 'Y') {
					// ignore
				}else {
					a = false;
				}
			}else {
				a = false;
			}
		}
		
	}
	
}
