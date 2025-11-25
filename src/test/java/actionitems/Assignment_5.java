package actionitems;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class Assignment_5 {
    public static void main(String[] args) throws InterruptedException {
        //create an arraylist to store 3 actual zip codes
        ArrayList<String> ZipCodes = new ArrayList<>();
        ZipCodes.add("11218");
        ZipCodes.add("11219");
        ZipCodes.add("11220");

        //chromeOptions maximized + incognito mode
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized", "incognito");

        //initialize the webdriver
        WebDriver driver = new ChromeDriver(options);

        //loop through each zip code
        for (String zip : ZipCodes) {

            //navigate to weight watchers home page
            driver.navigate().to("https://www.weightwatchers.com/us/");
            //wait 2 seconds
            Thread.sleep(2000);

            //click on Find a Workshop
            driver.findElements(By.xpath("//span[text()='Find a Workshop']")).get(0).click();
            //wait 2 seconds
            Thread.sleep(2000);

            //click on in person link
            driver.findElement(By.xpath("//span[text()='In-Person']")).click();
            //wait 2 seconds
            Thread.sleep(2000);

            //enter zip code on search field pass the zip variable and store locater as a web element
            WebElement searchField = driver.findElement(By.xpath("//*[@id='location-search']"));
            searchField.clear();
            searchField.sendKeys(zip);

            //click on search button
            WebElement searchButton = driver.findElement(By.xpath("//*[@id='location-search-cta']"));
            searchButton.click();
            //wait 3 seconds
            Thread.sleep(3000);

            //scroll down to studio address
            JavascriptExecutor jse = (JavascriptExecutor) driver;
            jse.executeScript("scroll(0,340)");
            Thread.sleep(2000);

            //store the links of the studios in an array list
            ArrayList<WebElement> studioLinks = new ArrayList<>(driver.findElements(By.xpath("//*[@id='location-2001880']")));
            //click on the first studio link
            studioLinks.get(0).click();
            //wait 2 seconds
            Thread.sleep(2000);


            //capture the studio address and print it
            WebElement studioAddress = driver.findElement(By.xpath("//div[@class='address-FnT8k']"));
            String FullAddress = studioAddress.getText();
            System.out.println("Full Address: " + FullAddress);

            //Scroll down to schedule section
            WebElement schedule = driver.findElement(By.xpath("//div[@class='title-UbUc9']"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", schedule);
            //wait 2 seconds
            Thread.sleep(2000);

            //capture and print the full table of the schedule
            WebElement fullSchedule = driver.findElement(By.xpath("//*[@class='scheduleContainerMobile-ps6Rm']"));
            String ScheduleTable = fullSchedule.getText();
            System.out.println("Full Schedule:" + ScheduleTable);

            //go back
            driver.navigate().back();
            Thread.sleep(2000);






        }//end of loop


    }//end of main
}//end of class
