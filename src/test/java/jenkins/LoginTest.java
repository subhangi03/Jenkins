package jenkins;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginTest {
	WebDriver driver;
	@Test
	public void logintest() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/reel/1190405149376576");
		driver.manage().window().maximize();
	}
}
