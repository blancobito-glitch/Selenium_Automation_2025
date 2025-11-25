package actionitems;

import Reusable_Methods.Static_Methods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Assignment_7 {
        public static void main(String[] args) {
            WebDriver driver = Static_Methods.setUpDriver();
            driver.get("https://www.mlcalc.com");

            // Enter Purchase Price
            // Clear the field before entering new value
            WebElement pPrice = driver.findElement(By.xpath("//*[@id='ma']"));
            //clear the field
            pPrice.clear();
            Static_Methods.sendKeysMethod(driver, "//*[@name='ma']", "450000", "Purchase Price");

            // Enter Down Payment
            // Clear the field before entering new value
            WebElement dPayment = driver.findElement(By.xpath("//*[@id='dp']"));
            //clear the field
            dPayment.clear();
            Static_Methods.sendKeysMethod(driver, "//*[@id='dp']", "35", "Down Payment");

            // Enter Loan Term
            // Clear the field before entering new value
            WebElement mTerm = driver.findElement(By.xpath("//*[@id='mt']"));
            //clear the field
            mTerm.clear();
            Static_Methods.sendKeysMethod(driver, "//*[@id='mt']", "25", "Mortgage term");

            // Enter Interest Rate
            // Clear the field before entering new value
            WebElement iRate = driver.findElement(By.xpath("//*[@id='ir']"));
            //clear the field
            iRate.clear();
            Static_Methods.sendKeysMethod(driver, "//*[@id='ir']", "3", "Interest Rate");

            //click on Show Advanced Options
            Static_Methods.clickMethodByIndex(driver, "//*[text()='Show advanced options']", 0, "Show Advanced Options");

            // Select Start Month
            Static_Methods.selectByVisibleText(driver, "//select[@name='sm']", "Jul", "Start Month");

            // Click Calculate
            Static_Methods.clickMethod(driver, "//*[@value='Calculate']", "Calculate Button");

            // If a new tab opens, switch to it (example: index 1)
            // Static_Methods.switchToTabByIndex(driver, 1);

            // Capture Monthly Payment
            String monthlyPayment = Static_Methods.getTextMethod(driver, "//*[@style='font-size: 32px']", "Monthly Payment");
            System.out.println("The Monthly Payment is: " + monthlyPayment);


            driver.quit();


    }//end of main

}//end of class
