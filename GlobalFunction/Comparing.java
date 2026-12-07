package GlobalFunction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Comparing {

	public static void compare(WebDriver driver, boolean forName, boolean forMail) throws InterruptedException{
		
		String name = "";
		String mail = "";
		
		WebElement userName = driver.findElement(By.xpath("//topbar/div/div[2]/div[1]/div/span"));
		String text = userName.getText();
		// Split '\' from the text
		String[] parts = text.split("\\\\");
		if (parts.length > 0) {
	        name = parts[0].trim();
	        mail = parts[1].trim();
	    }
		
		System.out.println("Company Name: " + name);
		System.out.println("Email Address: " + mail);
		Thread.sleep(1200);
		
		// Measure the Company Name
		if (name.length() > 5) {
			forName = true;
		}else {
			forName = false;
		}
		
		// Measure the Email Address
		if (mail.length() > 5) {
			forMail = true;
		}else {
			forMail = false;
		}
		
	}
	
}
