package pageobjectmodel;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPage2 {
       WebDriver driver;

 LoginPage2(WebDriver driver)
 {
	this.driver=driver; 
	PageFactory.initElements(driver,this);//this driver is applicable
	//for all web elements, initiates all the web element using single driver
 }
//@FindBy(xpath="//input[@placeholder='Username']") WebElement username;
@FindBy(how=How.XPATH, using="//input[@placeholder='Username']") WebElement username;;
 @FindBy(xpath="//input[@placeholder='Password']") WebElement password;
@FindBy(xpath="//button[normalize-space()='Login']") WebElement loginbtn;
@FindBy(tagName="a") List<WebElement> links;

public void setUsername(String user)
{
username.sendKeys(user);	
}
public void setPassword(String pwd)
{
password.sendKeys(pwd);	
}
public void clickLogin()
{
loginbtn.click();	
}

}