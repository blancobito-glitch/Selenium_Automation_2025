package actionitems;

import Reusable_Methods.Annotation_Methods;
import Reusable_Methods.Static_Method_Logger;
import com.relevantcodes.extentreports.LogStatus;
import org.testng.annotations.Test;

public class Assignment_8 extends Annotation_Methods {

    @Test
    public void MonthlyPaymentCalculation() {
            //navigate to mlcalc home
            driver.navigate().to("https://www.mlcalc.com");
            //enter purchase price
            Static_Method_Logger.sendKeysMethod(driver,"//*[@id='ma']","450000","Purchase Price Field",logger);
            //enter down payment
            Static_Method_Logger.sendKeysMethod(driver,"//*[@id='dp']","90000","Down Payment Field",logger);
            //click on calculate
            Static_Method_Logger.clickMethod(driver,"//*[@value='Calculate']","Calculate Button",logger);
            //capture monthly payment
            String monthlyPayment = Static_Method_Logger.getTextMethod(driver,"//*[@style='font-size: 32px']","Monthly Payment Text",logger);
            System.out.println("Monthly Payment is: " + monthlyPayment);
            logger.log(LogStatus.INFO,"Monthly Payment is: " + monthlyPayment);
        }//end of test

    @Test(priority = 2)
    public void FidelIsCare() throws InterruptedException {
        //navigate to fideliscare home
        driver.navigate().to("https://www.fideliscare.org");
        //click on shop for a plan
        Static_Method_Logger.clickMethod(driver,"//*[@id='root-3']","Shop for a Plan Link",logger);
        Thread.sleep(2500);
        //click on medicare advantage plus
        Static_Method_Logger.clickMethod(driver,"//*[text()='Medicaid Advantage Plus']","Medicare Advantage Plans Link",logger);
        Thread.sleep(2500);
        //scroll down to make the element visible
        Static_Method_Logger.scrollIntoViewByIndex(driver,"//*[@class='card-title']",2, "Find a Doctor Link",logger);
        Thread.sleep(2500);
        //click on find a doctor
        Static_Method_Logger.clickMethodByIndex(driver,"//*[@type='button']",8,"Find a Doctor Link",logger);
        Thread.sleep(3500);
        //capture contact me
        String doctorText = Static_Method_Logger.getTextMethod(driver,"//*[@class='content-section']","Doctor Text",logger);
        System.out.println("Doctor Text is: " + doctorText);
        logger.log(LogStatus.INFO,"Doctor Text is: " + doctorText);
    }//end of test 2

    @Test(priority = 3)
    public void NorthWesternMutualHomeInsurance() throws InterruptedException {
        //navigate to northwestern mutual home
        driver.navigate().to("https://www.northwesternmutual.com");
        Thread.sleep(2500);
        //click on insurance
        Static_Method_Logger.clickMethod(driver,"//*[@id='nmx-nav-link-primary-insurance']","Insurance Link",logger);
        Thread.sleep(2500);
        //click on get insurance
        Static_Method_Logger.clickMethod(driver,"//*[@id='insurance-hero-cta-primary']","Get Insurance",logger);
        Thread.sleep(2500);
        //click on buy home insurance
        Static_Method_Logger.clickMethod(driver, "//*[@id='fafa-interactive-flow-goal-card-buy-a-home']","Buy Home Insurance",logger);
        Thread.sleep(2500);
        //click on next button
        Static_Method_Logger.clickMethodByIndex(driver,"//*[@type='button']",12,"Next Button",logger);
        Thread.sleep(3500);
        //enter age
        Static_Method_Logger.sendKeysMethod(driver,"//*[@id='in-page-lead-form-age-input']","30","Age Field",logger);
        Thread.sleep(1500);
        //enter zip code
        Static_Method_Logger.sendKeysMethod(driver,"//*[@id='in-page-lead-form-zip-input']","10454","Zip Code Field",logger);
        Thread.sleep(1500);
        //select household income
        Static_Method_Logger.selectByVisibleText(driver,"//*[@id='in-page-lead-form-income-range-select']","$50,000 to $74,999","Household Income Dropdown",logger);
        Thread.sleep(1500);
        //click on next button
        Static_Method_Logger.clickMethodByIndex(driver,"//*[@id='in-page-lead-step-2-next-button']",0,"Next Button",logger);
        Thread.sleep(2500);
        //enter first name
        Static_Method_Logger.sendKeysMethod(driver,"//*[@id='in-page-lead-form-first-name-input']","John","First Name Field",logger);
        Thread.sleep(1500);
        //enter last name
        Static_Method_Logger.sendKeysMethod(driver,"//*[@id='in-page-lead-form-last-name-input']","Doe","Last Name Field",logger);
        Thread.sleep(1500);
        //click on next button
        Static_Method_Logger.clickMethodByIndex(driver,"//*[@id='in-page-lead-step-3-next-button']",0,"Next Button",logger);
        Thread.sleep(2500);
        //enter phone number
        Static_Method_Logger.sendKeysMethod(driver,"//*[@id='in-page-lead-form-phone-input']","347-555-1234","Phone Number Field",logger);
        Thread.sleep(1500);
        //enter email address
        Static_Method_Logger.sendKeysMethod(driver,"//*[@id='in-page-lead-form-email-input']","john.doe@gmail.com","Email Address Field",logger);
        Thread.sleep(1500);
        //click on submit button
        Static_Method_Logger.clickMethodByIndex(driver,"//*[@type='submit']",1,"Submit Button",logger);
        Thread.sleep(3500);
        //capture waiting longer than expected text
        String Expectedtext = Static_Method_Logger.getTextMethod(driver,"//*[@class='sc-gKseQn iCNYCE']","Longer Than Expected",logger);
        System.out.println("Oops: " + Expectedtext);
        logger.log(LogStatus.INFO,"Thank You Text is: " + Expectedtext);
    }//end of test 3
}//end of class