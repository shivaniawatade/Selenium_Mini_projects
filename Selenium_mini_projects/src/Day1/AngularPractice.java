package Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class AngularPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.findElement(By.name("name")).sendKeys("Shivani Awatade");
		driver.findElement(By.name("email")).sendKeys("abc99876@gmail.com");
	    driver.findElement(By.id("exampleInputPassword1")).sendKeys("212356");
	    driver.findElement(By.id("exampleCheck1")).click();
	    WebElement drop = driver.findElement(By.id("exampleFormControlSelect1"));
	    Select down= new Select(drop);
	    down.selectByIndex(0);
	    driver.findElement(By.id("inlineRadio2")).click();
	    driver.findElement(By.name("bday")).sendKeys("24-09-2006");
	    driver.findElement(By.xpath("//input[@class='btn btn-success']")).click();
	    
	}

}
