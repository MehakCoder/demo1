package githubaction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
         driver.manage().window().maximize();
         driver.findElement(By.className("login_logo"));
         System.out.println("Test Passed");
        driver.quit();

	}

}
