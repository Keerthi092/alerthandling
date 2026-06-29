package test;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AlertsPage;

public class AlertsTest extends BaseTest {

    WebDriver driver;
    BaseTest driverManager;
    AlertsPage automationAlert;

    @BeforeClass
//    @Parameters("browser")
    public void startDriver() {
        driverManager = new BaseTest();
        driver = driverManager.setUp();

        automationAlert = new AlertsPage(driver);
    }

    @Test(priority = 1)
    public void handleSimpleAlertTest() {

        // Simple Alert - OK
        automationAlert.clickAlertWithOk();
        automationAlert.clickAlertWithdanger();

        Alert alert = driver.switchTo().alert();
        System.out.println("Simple Alert Text: " + alert.getText());

        alert.accept();
    }

    @Test(priority = 2)
    public void handleAlertConfirmTest() {

        // Confirm Alert - OK / Cancel
        automationAlert.clickAlertWithCancel();
        automationAlert.clickAlertWithprimary();

        Alert alert = driver.switchTo().alert();
        System.out.println("Confirm Alert Text: " + alert.getText());

        alert.accept();  

        WebElement para = driver.findElement(By.id("demo"));
        
        Assert.assertEquals(para.getText(),"You pressed Ok");
        System.out.println("Confirm Alert Result: " + para.getText());
    }
    @Test(priority = 2)
    public void handleAlertDismissTest() {

        // Confirm Alert - OK / Cancel
        automationAlert.clickAlertWithCancel();
        automationAlert.clickAlertWithprimary();

        Alert alert = driver.switchTo().alert();
        System.out.println("Confirm Alert Text: " + alert.getText());

        alert.dismiss();  // Cancel

        WebElement para = driver.findElement(By.id("demo"));
        Assert.assertEquals(para.getText(),"You Pressed Cancel");
        System.out.println("Confirm Alert Result: " + para.getText());
    }


    @Test(priority = 3)
    public void handlePromptAlertTest() {

        // Prompt Alert - Textbox
        automationAlert.clickAlertWithTextbox();
        automationAlert.clickAlertWithinfo();

        Alert alert = driver.switchTo().alert();
        System.out.println("Prompt Alert Text: " + alert.getText());

        alert.sendKeys("Keerthi");
        alert.accept();

        WebElement result = driver.findElement(By.id("demo1"));
        Assert.assertEquals(result.getText(), "Hello Keerthi How are you today");
        System.out.println("Prompt Alert Result: " + result.getText());
    }
}