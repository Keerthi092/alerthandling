package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.chrome.ChromeDriver;
public class AlertsPage {
    WebDriver driver;
    
    
    public AlertsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(partialLinkText = "Alert with OK")
    WebElement alertWithOk;

    @FindBy(css = ".btn-danger")
    WebElement alertWithdanger;

    @FindBy(partialLinkText = "Cancel")
    WebElement alertWithCancel;

    @FindBy(css = ".btn-primary")
    WebElement alertWithprimary;

    @FindBy(id = "demo")
    WebElement alertWithid;

    @FindBy(partialLinkText = "Textbox")
    WebElement alertWithText;

    @FindBy(css = ".btn-info")
    WebElement alertWithinfo;


    @FindBy(id = "demo1")
    WebElement alertWithdemo1;

    public void clickAlertWithOk() {
        alertWithOk.click();
    }
    public void clickAlertWithdanger() {
        alertWithdanger.click();

    }

    public void acceptAlert() {
        driver.switchTo().alert().accept();
    }
    public void clickAlertWithCancel() {
        alertWithCancel.click();
    }
    public void clickAlertWithprimary() {
        alertWithprimary.click();

    }
    public void dismissAlert() {
        driver.switchTo().alert().dismiss();
    }
    public String getAlertText() {
        return alertWithid.getText();

    }
    public void clickAlertWithTextbox() {
        alertWithText.click();
    }
    public void clickAlertWithinfo() {
        alertWithinfo.click();
    }

    public String handlePromptAlert(String Keerthi) {
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(Keerthi);
        alert.accept();
        return alertWithdemo1.getText();
    }

}
