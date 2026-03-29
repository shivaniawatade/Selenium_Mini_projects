package Alert;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class WindowsAssign1 {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		// TODO Auto-generated method stub
		driver.get("https://the-internet.herokuapp.com/windows");
		driver.findElement(By.xpath("//div/a[contains(text(),'Click Here')]")).click();
		Set<String> Windows= driver.getWindowHandles();
		Iterator<String> it= Windows.iterator();
		String parent= it.next();
		String child= it.next();
		driver.switchTo().window(child);
		String x=driver.findElement(By.xpath("//div[@class='example']")).getText();
		System.out.println(x);
		driver.switchTo().window(parent);
		String y=driver.findElement(By.xpath("//div[@class='example']/h3")).getText();
		System.out.println(y);
		

	}

}
