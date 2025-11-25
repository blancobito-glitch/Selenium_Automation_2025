package Reusable_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;

public class Static_Methods {


    //method to click on any element
    public static void clickMethod(WebDriver driver, String xpath, String elementNamee){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
        }catch ( Exception e){
            System.out.println("Unable to click on element " + elementNamee + " " + e);

        }//end of try catch

    }//end of click method

    //method to click on any element by index
    public static void clickMethodByIndex(WebDriver driver, String xpath, int index, String elementNamee){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath))).get(index).click();
        }catch ( Exception e){
            System.out.println("Unable to click on element " + elementNamee + " " + e);

        }//end of try catch

    }//end of click method by index

    //method to send keys on any element
    public static void sendKeysMethod(WebDriver driver, String xpath, String userValue, String elementNamee){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).sendKeys(userValue);
        }catch ( Exception e){
            System.out.println("Unable to send keys on element " + elementNamee + " " + e);

        }//end of try catch

    }//end of send keys method

    //method to return a value from any element using getText
    public static String getTextMethod(WebDriver driver, String xpath, String elementName) {
    //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
     //initialize a return value so it can be returned outside the try catch
     String returnValue = "";
      try{
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
       } catch (Exception e) {
          System.out.println("Unable to get text on element " + elementName + " " + e);
     }//end of try catch
      return returnValue;
    }//end of get text method

    //method for chromeOptions setup with webdriver
    public static WebDriver setUpDriver(){
        //initialize the ChromeOptions object
        ChromeOptions options = new ChromeOptions();
        //add maximized argument to the chrome options
        options.addArguments("start-maximized");
        //add incognito argument to the chrome options
        options.addArguments("incognito");

        //define the webdriver with chrome options
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        return driver;



    }//end of setup driver method

    //method for select by visible text
    public static void selectByVisibleText(WebDriver driver, String xpath, String userValue, String elementNamee){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).sendKeys(userValue);
        }catch ( Exception e){
            System.out.println("Unable to select by visible text on element " + elementNamee + " " + e);

        }//end of try catch

    }//end of select by visible text method

    //method to switch to tabs
    public static void switchToTabsByIndex(WebDriver driver, int tabIndex){
        try{
            ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(tabs.get(tabIndex));
        }catch (Exception e){
            System.out.println("Unable to switch to tab by index " + tabIndex + " " + e);

        }//end of try catch

    }//end of switch to tab by index method



}//end of class
