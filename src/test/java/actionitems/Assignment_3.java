package actionitems;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_3 {
    public static void main(String[] args) throws InterruptedException {
        //initialize and define the WebDriver
        WebDriver driver = new ChromeDriver();

        //navigate to brave website
        driver.navigate().to("https://search.brave.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        //enter keyword soccer on the search field
        driver.findElement(By.xpath("//*[@name='q']")).sendKeys("soccer");
        Thread.sleep(3000);

        //click on search button
        driver.findElement(By.xpath("//*[@id='submit-button']")).click();
        Thread.sleep(2000);

        //capture the showing results for and print it
        String results = driver.findElement(By.xpath("//*[@id='info-banners']")).getText();
        System.out.println(" " + results);

    }//end of main
}//end of class
