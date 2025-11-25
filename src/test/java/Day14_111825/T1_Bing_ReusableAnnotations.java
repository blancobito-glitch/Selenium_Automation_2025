package Day14_111825;

import Reusable_Methods.Annotation_Methods;
import Reusable_Methods.Static_Method_Logger;
import com.relevantcodes.extentreports.LogStatus;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class T1_Bing_ReusableAnnotations extends Annotation_Methods {

    @Test
    public void getCoPilotInfo() throws InterruptedException {
        //navigate to bing home page
        driver.navigate().to("https://www.bing.com");
        Thread.sleep(2000);
        //click on copilot icon
        Static_Method_Logger.clickMethod(driver,"//*[@class='customIcon']", "CoPilot Icon", logger);
        //ArrayList to switch to the new tab
       Static_Method_Logger.switchToTabsByIndex( driver,1,logger);
        String result = Static_Method_Logger.getTextMethod(driver,"//*[@class='text-xl']","Text Info",logger);
        System.out.println("CoPilot info: " + result);
        logger.log(LogStatus.INFO,"CoPilot info: " + result);
    }//end of test 1

    @Test(dependsOnMethods = "getCoPilotInfo")
    public void sendMessageAndVerify() {
        Static_Method_Logger.sendKeysMethod(driver,"//*[@id='userInput']","Testing","Text Field",logger);
        Static_Method_Logger.clickMethod(driver,"//*[@data-testid='submit-button']","Send Button",logger);
        String message = Static_Method_Logger.getTextMethod(driver,"//*[@data-testid='date-divider']","Message Text",logger);
        System.out.println("Message info: " + message);
        logger.log(LogStatus.INFO,"Message info: " + message);
    }//end of test 2

}//end of class
