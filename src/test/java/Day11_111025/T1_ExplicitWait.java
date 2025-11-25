package Day11_111025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class T1_ExplicitWait {
    public static void main(String[] args) {

        //set up your webdriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to bing home page
        driver.navigate().to("https://www.bing.com");

        //set up your explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //search for a keyword on bing search field(if there's more than one variable matching xpath use visibilityofallelements and specify the index)
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@name='q']"))).get(0).sendKeys("Cars");
        //click on search icon
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='search_icon']"))).click();
        //capture the search number and print it
        String searchResult = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='sb_count']"))).getText();
        System.out.println("Search result is: " + searchResult);

    }//end of main
}//end of class
