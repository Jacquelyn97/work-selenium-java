package GlobalFunction;

import java.util.*;

import org.openqa.selenium.*;

public class WebElementList {

	private WebDriver driver;
	
	public WebElementList(WebDriver driver) {
		this.driver = driver;
	}
	/* Get Text From List<WebElement> And It Have Split Function */
	public List<String> getTextFromWebElements(By locator, String split){
		List<WebElement> elements = driver.findElements(locator);
        List<String> textList = new ArrayList<String>();

        try {
            Thread.sleep(1000);
            for (WebElement element : elements) {
                Thread.sleep(1000);
                String text = element.getText();
                String[] parts = text.split(split);
                if (parts.length > 0) {
    		        String name = parts[0].trim();
    		        textList.add(name.toUpperCase());
    		        Thread.sleep(1000);
    		    }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return textList;
	}
	
	/* Normal Get Text From List<WebElement> */
	public List<String> getTextWithoutSplit(By locator){
		List<WebElement> elements = driver.findElements(locator);
        List<String> textList = new ArrayList<String>();
        
        try {
            Thread.sleep(1000);
            for (WebElement element : elements) {
                Thread.sleep(1000);
                String text = element.getText();
                textList.add(text.trim());
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return textList;
        
	}
	
}
