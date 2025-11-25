package actionitems;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static javax.swing.UIManager.get;

public class AAA {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //navigate to geico home page
        driver.navigate().to("https://www.geico.com");
        Thread.sleep(2500);
        //enter zip code
        try {
            WebElement zipInput = driver.findElement(By.xpath("//*[@name='user-zip']]"));
            zipInput.clear();
            zipInput.sendKeys("10454");
            Thread.sleep(1500);
        } catch (Exception e) {
            System.out.println("ZIP field not found: " + e.getMessage());
        }

        // Click "Get Quote"
        try {
            driver.findElement(By.xpath("//button[contains(text(),'Get Quote') or contains(text(),'Quote')]")).click();
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println("Get Quote button failed: " + e.getMessage());
        }

        //Select Homeowners
        try {
            WebElement homeowners = driver.findElement(By.xpath("//a[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'homeowners')]"));
            homeowners.click();
            Thread.sleep(2500);
        } catch (Exception e) {
            System.out.println("Homeowners link not found: " + e.getMessage());
        }

        // Click "Start My Quote"
        try {
            WebElement startQuote = driver.findElement(By.xpath("//button[contains(text(),'Start My Quote') or contains(text(),'Get Quote')]"));
            startQuote.click();
            Thread.sleep(4000);
        } catch (Exception e) {
            System.out.println("Start Quote button failed: " + e.getMessage());
        }

        //Enter First Name, Last Name, DOB
        try {
            driver.findElement(By.xpath("//input[@id='firstName' or contains(@name,'firstName')]")).sendKeys("John");
            driver.findElement(By.xpath("//input[@id='lastName' or contains(@name,'lastName')]")).sendKeys("Doe");
            driver.findElement(By.xpath("//input[@id='dateOfBirth' or contains(@name,'dob')]")).sendKeys("01/01/1980");
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Name/DOB fields failed: " + e.getMessage());
        }
        //Click Next
        try {
            driver.findElement(By.xpath("//button[contains(text(),'Next') or contains(text(),'Continue')]")).click();
            Thread.sleep(4000);
        } catch (Exception e) {
            System.out.println("First Next button failed: " + e.getMessage());
        }

        //Enter Address
        try {
            WebElement addressField = driver.findElement(By.xpath("//input[@id='street1' or contains(@name,'address')]"));
            addressField.sendKeys("123 Main St");
            Thread.sleep(1500);

            // City, State (if separate fields)
            try {
                driver.findElement(By.xpath("//input[contains(@name,'city')]")).sendKeys("New York");
                driver.findElement(By.xpath("//input[contains(@name,'state')]")).sendKeys("NY");
                Thread.sleep(1000);
            } catch (Exception ignored) {}
        } catch (Exception e) {
            System.out.println("Address input failed: " + e.getMessage());
        }

        //Click Next
        try {
            driver.findElement(By.xpath("//button[contains(text(),'Next') or contains(text(),'Continue')]")).click();
            Thread.sleep(4000);
        } catch (Exception e) {
            System.out.println("Second Next button failed: " + e.getMessage());
        }

        //Capture & Print Final Message
        Thread.sleep(5000);  // Wait for final result

        try {
            WebElement errorMsg = driver.findElement(By.xpath("//*[contains((text()'call this number']"));

            String message = errorMsg.getText();
            System.out.println("\nFINAL RESULT:");
            System.out.println(message);

            // Extract phone number
            String phone = message.replaceAll(".*(\\d{3}-\\d{3}-\\d{4}|1-800-\\d{3}-\\d{4}).*", "$1");
            if (phone.matches("\\d{3}-\\d{3}-\\d{4}|1-800-\\d{3}-\\d{4}")) {
                System.out.println("CALL THIS NUMBER: " + phone);
            }

        } catch (Exception e) {
            System.out.println("No error message found. Quote may have processed online.");
        }


    }//end of main

}//end of class
