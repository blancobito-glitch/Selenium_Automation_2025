package Reusable_Methods;

import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;

public class Static_Method_Logger {
    //method to click on any element
    public static void clickMethod(WebDriver driver, String xpath, String elementNamee, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))).click();
            status.log(LogStatus.PASS, "Successfully clicked on " + elementNamee);
        }catch ( Exception e){
            System.out.println("Unable to click on element " + elementNamee + " " + e);
            status.log(LogStatus.FAIL, "Unable to click on element " + elementNamee + " " + e);

        }//end of try catch

    }//end of click method

    //method to click on any element by index
    public static void clickMethodByIndex(WebDriver driver, String xpath, int index, String elementNamee, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath))).get(index).click();
            status.log(LogStatus.PASS, "Successfully clicked on " + elementNamee);
        }catch ( Exception e){
            System.out.println("Unable to click on element " + elementNamee + " " + e);
            status.log(LogStatus.FAIL, "Unable to click on element " + elementNamee + " " + e);

        }//end of try catch

    }//end of click method by index

    //method to send keys on any element
    public static void sendKeysMethod(WebDriver driver, String xpath, String userValue, String elementNamee, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            element.clear();
            element.sendKeys(userValue);
            status.log(LogStatus.PASS, "Successfully sent keys on element " + elementNamee);
        }catch ( Exception e){
            System.out.println("Unable to send keys on element " + elementNamee + " " + e);
            status.log(LogStatus.FAIL, "Unable to send keys on element " + elementNamee + " " + e);

        }//end of try catch

    }//end of send keys method

    //method to return a value from any element using getText
    public static String getTextMethod(WebDriver driver, String xpath, String elementName, ExtentTest status) {
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        //initialize a return value so it can be returned outside the try catch
        String returnValue = "";
        try{
            returnValue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
            status.log(LogStatus.PASS, "Successfully captured text on element " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to get text on element " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to get text on element " + elementName + " " + e);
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
    public static void selectByVisibleText(WebDriver driver, String xpath, String userValue, String elementNamee, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).sendKeys(userValue);
            status.log(LogStatus.PASS, "Successfully selected by visible text on element " + elementNamee);
        }catch ( Exception e){
            System.out.println("Unable to select by visible text on element " + elementNamee + " " + e);
            status.log(LogStatus.FAIL, "Unable to select by visible text on element " + elementNamee + " " + e);

        }//end of try catch

    }//end of select by visible text method

    //method to switch to tabs
    public static void switchToTabsByIndex(WebDriver driver, int tabIndex, ExtentTest status){
        try{
            ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
            driver.switchTo().window(tabs.get(tabIndex));
            status.log(LogStatus.PASS, "Successfully switched to tab by index " + tabIndex);
        }catch (Exception e){
            System.out.println("Unable to switch to tab by index " + tabIndex + " " + e);
            status.log(LogStatus.FAIL, "Unable to switch to tab by index " + tabIndex + " " + e);

        }//end of try catch

    }//end of switch to tab by index method

    //method to scroll into view
    public static void scrollIntoView(WebDriver driver, String xpath, String elementName, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            status.log(LogStatus.PASS, "Successfully scrolled into view of element " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to scroll into view of element " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to scroll into view of element " + elementName + " " + e);
        }//end of try catch
    }//end of scroll into view method


    //method to scroll into view by index
    public static void scrollIntoViewByIndex(WebDriver driver, String xpath, int index, String elementName, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            WebElement element = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(xpath))).get(index);
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            status.log(LogStatus.PASS, "Successfully scrolled into view of element " + elementName);
        } catch (Exception e) {
            System.out.println("Unable to scroll into view of element " + elementName + " " + e);
            status.log(LogStatus.FAIL, "Unable to scroll into view of element " + elementName + " " + e);
        }//end of try catch
    }//end of scroll into view by index method

    //method to sendkeys by index
    public static void sendKeysMethodByIndex(WebDriver driver, String xpath, int index, String userValue, String elementNamee, ExtentTest status){
        //define explicit wait here
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try{
            WebElement element = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(xpath))).get(index);
            element.clear();
            element.sendKeys(userValue);
            element.submit();
            status.log(LogStatus.PASS, "Successfully sent keys on element " + elementNamee);
        }catch ( Exception e){
            System.out.println("Unable to send keys on element " + elementNamee + " " + e);
            status.log(LogStatus.FAIL, "Unable to send keys on element " + elementNamee + " " + e);
        }//end of try catch
    }//end of send keys method by index

}//end of class
