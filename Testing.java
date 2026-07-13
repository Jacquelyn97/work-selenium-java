package GlobalFunction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

	public static void login(WebDriver driver, String email, String pwd) throws InterruptedException{
		
		String title = driver.getTitle();
		System.out.println(title);
		// Login
		WebElement aInput = driver.findElement(By.name("userNameOrEmailAddress"));
		Thread.sleep(1000);
		aInput.sendKeys(email);
		System.out.println("Login account: " + email);
		Thread.sleep(1000);
		WebElement bInput = driver.findElement(By.id("inputPass"));
		Thread.sleep(1000);
		bInput.sendKeys(pwd);
		System.out.println("Password: " + pwd);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='Log in']")).click();
		
	}
	
}
