package Alert;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Alert {
      public static void main(String[]args) throws InterruptedException {
    	  WebDriver driver= new EdgeDriver();
    	  String name="shivani";
    	  driver.get("https://rahulshettyacademy.com/AutomationPractice/");
    	  driver.findElement(By.id("name")).sendKeys(name);
    	  driver.findElement(By.cssSelector("[id='alertbtn']")).click();
    	  System.out.println(driver.switchTo().alert().getText());
    	  driver.switchTo().alert().accept();
    	  Thread.sleep(2000);
    	  driver.findElement(By.id("confirmbtn")).click();
    	  System.out.println(driver.switchTo().alert().getText());
    	  driver.switchTo().alert().dismiss();
    	  
      }
}
