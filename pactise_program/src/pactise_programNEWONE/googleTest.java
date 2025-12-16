package pactise_programNEWONE;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class googleTest {
	public static void main(String[] args) {

        // 1. Set the path to chromedriver.exe
        System.setProperty("webdriver.chrome.driver", "C:\\SeleniumDrivers\\chromedriver.exe");

        // 2. Create a new instance of Chrome browser
        WebDriver driver = new ChromeDriver();

        // 3. Open Google website
        driver.get("https://www.google.com");

        // 4. Print the title of the page
        System.out.println("Page Title is: " + driver.getTitle());

        // 5. Close the browser
        driver.quit();
    }
}
