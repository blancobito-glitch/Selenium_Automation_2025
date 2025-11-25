package actionitems;

import Reusable_Methods.Annotation_Methods;
import Reusable_Methods.Static_Method_Logger;
import com.relevantcodes.extentreports.LogStatus;
import org.testng.annotations.Test;

public class Assignment_9 extends Annotation_Methods {

    @Test
    public void NorthWesternMutuallifenmoney() throws InterruptedException {
        //navigate to northwestern mutual home page
        driver.navigate().to("https://www.northwesternmutual.com");
        //click on life and money tab
        Static_Method_Logger.clickMethod( driver, "//*[@id='nmx-nav-link-primary-life-and-money']","Life and Money Tab", logger);
        //click on investing for beginners
        Static_Method_Logger.clickMethod( driver, "//*[@aria-label='Investing for Beginners']","Investing for Beginners Link", logger);
        //click on how to build smart investment strategy
        Static_Method_Logger.clickMethod( driver, "//*[@class='text-xl pt-3 pb-8 font-medium flex-grow']","Smart Investment Strategy Link", logger);
        Thread.sleep(2000);
        //capture what are assets text
        String assetText = Static_Method_Logger.getTextMethod( driver, "//*[@class='hero__headline']","What are Assets Text", logger);
        System.out.println("Assets?: " + assetText);
        logger.log(LogStatus.INFO,"Assets?: " + assetText);
    }//end of test

    @Test(priority = 2)
    public void disabilityClaims() throws InterruptedException {
        //navigate to northwestern mutual home page
        driver.navigate().to("https://www.northwesternmutual.com");
        //click on claims tab
        Static_Method_Logger.clickMethod( driver, "//*[@class='nmx-nav-link nmx-nav-link-utility']","Claims Tab", logger);
        Thread.sleep(2000);
        //click on disability claims
        Static_Method_Logger.clickMethodByIndex( driver, "//*[@class='sc-fubCzh fjrqPI sc-dkAqVg fCyzum']",1,"Disability Claims Link", logger);
        Thread.sleep(2000);
        //enter first name
        Static_Method_Logger.sendKeysMethod( driver, "//*[@id='insured_first_name']","John","First Name Field", logger);
        //enter last name
        Static_Method_Logger.sendKeysMethod( driver, "//*[@id='insured_last_name']","Doe","Last Name Field", logger);
        //enter date of birth
        Static_Method_Logger.sendKeysMethod( driver, "//*[@id='insured_birth_date']","01/01/1990","Date of Birth Field", logger);
        //enter phone number
        Static_Method_Logger.sendKeysMethod( driver, "//*[@id='insured_phone_number']","3475551234","Phone Number Field", logger);
        //enter address
        Static_Method_Logger.sendKeysMethod( driver, "//*[@id='insured_mailing_address_1']","123 Main St","Address Field", logger);
        //enter city
        Static_Method_Logger.sendKeysMethod( driver, "//*[@id='insured_mailing_address_city']","Bronx","City Field", logger);
        //select state
        Static_Method_Logger.selectByVisibleText( driver, "//*[@id='insured_mailing_address_state']","NY","State Dropdown", logger);
        //enter zip code
        Static_Method_Logger.sendKeysMethod( driver, "//*[@id='insured_mailing_address_zip']","10454","Zip Code Field", logger);
        //send claims click yes
        Static_Method_Logger.clickMethod( driver,"//*[@id='insured_send_forms_to_insured_address-Yes']","Northwestern Mutual Group DI Insurance Yes Radio Button", logger);
        //disability date
        Static_Method_Logger.sendKeysMethod( driver, "//*[@id='date_disability_began']","01/01/2023","Disability Date Field", logger);
        //click on caused by
        Static_Method_Logger .clickMethod( driver, "//*[@id='disability_result_of-Accident/Injury']","Caused By Illness Radio Button", logger);
        //occupation dropdown
        Static_Method_Logger.selectByVisibleText( driver, "//*[@id='occupation_before_disability']","Dentist","Occupation Dropdown", logger);
        //click on no
        Static_Method_Logger.clickMethod( driver, "//*[@id='does_insured_have_nm_group_di_insurance-No']","Currently Working Yes Radio Button", logger);
        //click on insured
        Static_Method_Logger.clickMethod( driver, "//*[@id='di_notification_completed_by-Insured']","Claimant is Insured Yes Radio Button", logger);
        //click on submit button
        Static_Method_Logger.clickMethod( driver, "//*[@id='notice-of-disability-form-submit-button']","Submit Button", logger);
        Thread.sleep(2000);
        //capture received claim text
        String claimText = Static_Method_Logger.getTextMethod( driver, "//*[@class='sc-jSgvzq fOvkus nmx-col']","Received Claim Text", logger);
        System.out.println("Claim Received?: " + claimText);
        logger.log(LogStatus.INFO,"Claim Received?: " + claimText);

    }//end of test 2

}//end of class
