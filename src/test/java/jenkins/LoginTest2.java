package jenkins;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginTest2 {
	WebDriver driver;
	@Test
	public void logintest() {
		driver=new ChromeDriver();
		driver.get("https://x.com/");
		driver.manage().window().maximize();
	}
}
