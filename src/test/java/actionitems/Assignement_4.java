package actionitems;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.ArrayList;

public class Assignement_4 {
    public static void main(String[] args) throws InterruptedException {

        //chromeoptions for maximize and incognito
        ChromeOptions options = new ChromeOptions();
        //add maximized argument to the chrome options
        options.addArguments("start-maximized");
        //add incognito argument to the chrome options
        options.addArguments("incognito");

        //define the webdriver with chrome options
        WebDriver driver = new ChromeDriver(options);
        //arraylist for 3 doctors
        ArrayList <String> doctors = new ArrayList<>();
        doctors.add("Dentist");
        doctors.add("Pediatrician");
        doctors.add("Cardiologist");

        //Interate through the arraylist
        for (int i = 0; i < doctors.size(); i++) {
            //navigate to webmd
            driver.navigate().to("https://www.webmd.com");
            //verify page title
            String expectedTitle = "WebMD - Better information. Better health.";
            String actualTitle = driver.getTitle();
            if (actualTitle.equals(expectedTitle)){
                System.out.println("Title matches for WebMD");
            } else {
                System.out.println("Title doesn't match for WebMD. Actual title is " + actualTitle);
            }
            //click on find a doctor
            driver.findElement(org.openqa.selenium.By.xpath("//*[text()='Find a Doctor']")).click();
            //click on find providers by specialty
            driver.findElement(org.openqa.selenium.By.xpath("//*[text()='Find Providers by Specialty']")).click();
            //click on View All
            Thread.sleep(3000);
            driver.findElements(org.openqa.selenium.By.xpath("//*[@class='webmd-button webmd-button--text webmd-button--medium view-all-btn']")).get(0).click();
            //enter doctor from arraylist
            Thread.sleep(3000);
            driver.findElement(org.openqa.selenium.By.xpath("//*[@name='searchterm']")).sendKeys(doctors.get(i));
            //click on search button
            driver.findElement(org.openqa.selenium.By.xpath("//*[@class='webmd-button webmd-button--primary webmd-button--large is-stretch text-uppercase font-600']")).click();
            //capture and print search results
            Thread.sleep(3000);
            String results = driver.findElement(org.openqa.selenium.By.xpath("//*[@class='count-txt']")).getText();
            System.out.println("For " + doctors.get(i) + ", " + results);
            //split and print only the number of results using split method with int indexnumber
            String[] arrayResults = results.split(" ");
            System.out.println("Number of results for " + doctors.get(i) + " is " + arrayResults[0]);

        }//end of for loop
        //quit the driver
        driver.quit();
    }//end of main
}//end of class
