package Day6_102125;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T2_ChromeOptions {
    public static void main(String[] args) {
        //ChromeOptions is a command in selenium that utilizes some preconditions for your Chrome browser

        //initialize the ChromeOptions object
        ChromeOptions options = new ChromeOptions();
        //add maximized argument to the chrome options
        options.addArguments("start-maximized");
        //add incognito argument to the chrome options
        options.addArguments("incognito");
        //add headless argument to the chrome options
        //options.addArguments("headless");

        //define the webdriver with chrome options
        WebDriver driver = new ChromeDriver(options);

        //navigate to bing home page
        System.out.println("Navigating to bing home page");
        driver.navigate().to("https://www.bing.com");

        //add driver quit to end the session
        driver.quit();

    }//end of main
}//end of class