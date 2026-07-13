package GlobalFunction;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Webdriver {

	public WebDriver getWebdriver() {
		ChromeOptions option = new ChromeOptions();
		option.addArguments("incognito");
		
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver(option);
		/* <!-- */ driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); /* --> */
		
		return driver;
	}
	
	public WebDriver headlessWebdriver() {
		ChromeOptions option = new ChromeOptions();
		option.addArguments("incognito");
		option.addArguments("--headless");
		
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver(option);
		/* <!-- */ driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS); /* --> */
		
		return driver;
	}
	
}
