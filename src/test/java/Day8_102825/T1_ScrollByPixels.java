package Day8_102825;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_ScrollByPixels {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to mortgage calculator
        driver.navigate().to("https://www.mortgagecalculator.org");

        Thread.sleep(2500);

        //call the scrollBy method
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        //scroll towards the bottom of the page with 400 pixels
        jse.executeScript("scroll(0,400);");
        //wait 2.5 seconds before scrolling again
        Thread.sleep(2500);
        //scroll back up to the top of the page with -400 pixels
        jse.executeScript("scroll(0,-400);");


    }//end of main
}//end of class