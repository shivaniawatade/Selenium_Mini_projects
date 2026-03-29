package Alert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Place {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/country");
		driver.findElement(By.xpath("//div/select/option")).click();

	}

}
