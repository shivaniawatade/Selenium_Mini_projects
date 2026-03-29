package Day1;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class Scope {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		int c =driver.findElements(By.tagName("a")).size();
		System.out.println(c);
		WebElement footer= driver.findElement(By.id("gf-BIG"));
		System.out.println(footer.findElements(By.tagName("a")).size());
		WebElement columndriver= footer.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		System.out.println(columndriver.findElements(By.tagName("a")).size());
		int size=columndriver.findElements(By.tagName("a")).size();
		for(int i=1;i<size;i++) {
			String clickonlink= Keys.chord(Keys.CONTROL,Keys.ENTER);
			columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlink);
			Thread.sleep(5000L);
			
		}
		Set<String> abc=driver.getWindowHandles();//4
		Iterator<String> it=abc.iterator();
		while(it.hasNext())
		{
		   driver.switchTo().window(it.next());
		   System.out.println(driver.getTitle());
		
		}

	}

}
