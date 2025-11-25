package Day5_102025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;



public class T1_DataDriven {

    public static void main(String[] args) throws InterruptedException {

        //Initialize Arraylist for sports
        ArrayList<String> sports = new ArrayList<>();
        sports.add("Soccer");
        sports.add("Basketball");
        sports.add("Baseball");
        sports.add("Tennis");
        sports.add("Cricket");
        sports.add("Football");

        //define the webdriver here. NOTE: don't place it inside the for loop
        WebDriver driver = new ChromeDriver();

        //create a for loop to iterate through the entire sports Arraylist
        for (int i = 0; i < sports.size(); i++) {
            //navigate to bing website
            driver.navigate().to("https://www.bing.com");
            driver.manage().window().maximize(); //optional
            //enter a keyword from the sports arraylist on the search field
            driver.findElement(By.xpath("//*[@name='q']")).sendKeys(sports.get(i));
           //submit on the search field
            driver.findElement(By.xpath("//*[@name='q']")).submit();
            //wait for 2 seconds
            //Thread.sleep(2000);
            //capture and store the search results
            //String results = driver.findElement(By.xpath("//*[@id='b_tween_searchResults']")).getText();
            //print out the results
            //System.out.println("Results for " + sports.get(i) + " is: " + results);
        }//end of loop
    }//end of main
}//end of class
