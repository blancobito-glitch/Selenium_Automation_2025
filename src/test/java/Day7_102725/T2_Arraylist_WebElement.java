package Day7_102725;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T2_Arraylist_WebElement {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing home page
        driver.navigate().to("https://www.bing.com");
        //wait 3 seconds
        Thread.sleep(3000);

        //Store all the links on the webpage in an array list so we can click on the 4th link by its index
        ArrayList<WebElement> links = new ArrayList<>(driver.findElements(By.xpath("//*[@role='menuitem']")));
        //click on the 4th link using its index
        links.get(3).click();

    }//end of main
}//end of class
