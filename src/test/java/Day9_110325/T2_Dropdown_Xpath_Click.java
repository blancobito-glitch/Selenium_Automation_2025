package Day9_110325;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class T2_Dropdown_Xpath_Click {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //loop through list of months using Arraylist by passing the list values in your xpath text
        ArrayList<String> months = new ArrayList<>();
        months.add("Jan");
        months.add("Feb");
        months.add("Mar");
        months.add("Apr");
        months.add("May");



        for(int i = 0; i < months.size(); i++) {
            //navigate to mortgage calculator
            driver.navigate().to("https://www.mortgagecalculator.org");
            Thread.sleep(2500);
            //select month from the start month dropdown
            driver.findElement(By.xpath("//*[contains(@name,'start_month')]")).click();
            driver.findElement(By.xpath("//*[text()='" + months.get(i) + "']")).click();
            Thread.sleep(2500);
        }//end of for loop


        //navigate to mortgage calculator
        driver.navigate().to("https://www.mortgagecalculator.org");
        Thread.sleep(2500);
        //select december from the start month dropdown
        driver.findElement(By.xpath("//*[contains(@name,'start_month')]")).click();
        driver.findElement(By.xpath("//*[text()='Dec']")).click();


    }//end of main
}//end of class
