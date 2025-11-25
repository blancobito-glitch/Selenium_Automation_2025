package Day6_102125;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T3_Xpath_Text {
    public static void main(String[] args) throws InterruptedException {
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

        //navigate to uhc home page
        System.out.println("Navigating to UHC home page");
        driver.navigate().to("https://www.uhc.com");

        Thread.sleep(3000);

        //click on shop insurance link
        driver.findElement(By.xpath("//*[text()='Shop insurance']")).click();
        //click on health insurance plan link
        //Thread.sleep(2000);
        //driver.findElement(By.xpath("//*[text()='Health Insurance Plans']")).click();


    }//end of main
}//end of class
