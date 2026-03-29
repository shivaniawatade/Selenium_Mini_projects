package Day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class SslCerficate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EdgeOptions options=new EdgeOptions();
		//ChromeOptions options=new ChromeOptions()
		options.setAcceptInsecureCerts(true);
		
		WebDriver driver= new EdgeDriver(options);
		driver.get("https://expired.badssl.com/");
		System.out.println(driver.getTitle());

	}

}
