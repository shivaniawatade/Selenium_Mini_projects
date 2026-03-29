package Alert;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Base {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new EdgeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		String [] items= {"Cucumber","Brocolli","Beetroot"}; 
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		addItems(driver,items);
		driver.findElement(By.xpath("//img[@alt='Cart']")).click();
		driver.findElement(By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]")).click();
		//driver.findElement(By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input.promoCode")));
		driver.findElement(By.cssSelector("input.promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector("button.promoBtn")).click();
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("span.promoInfo")));
		System.out.println(driver.findElement(By.cssSelector("span.promoInfo")).getText());
		driver.findElement(By.xpath("//button[contains(text(),'Place Order')]")).click();
		WebElement place= driver.findElement(By.xpath("//div/select"));
		Select placed= new Select(place);
		placed.selectByValue("India");
		driver.findElement(By.cssSelector("input.chkAgree")).click();
		driver.findElement(By.xpath("//button[contains(text(),'Proceed')]")).click();
		

	}

	private static void addItems(WebDriver driver, String[] items) {
		// TODO Auto-generated method stubi
		int j=0;
		List<WebElement> itemlist=driver.findElements(By.cssSelector("h4.product-name"));
		for(int i=0;i<itemlist.size();i++) {
			String [] name= itemlist.get(i).getText().split("-");
			String listitems= name[0].trim();
			List itemsNeededList = Arrays.asList(items);
			if(itemsNeededList.contains(listitems)) {
				j++;
				driver.findElements(By.cssSelector("div[class='product-action'] button")).get(i).click();
				//driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();

				if(j==items.length) {
					break;
				}
			}
			
		}
		
		
		
	}

}
