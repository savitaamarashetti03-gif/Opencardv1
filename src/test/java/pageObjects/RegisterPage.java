package pageObjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage extends BasePage
{
  
  public RegisterPage(WebDriver driver)
  {
	  super(driver);
  }
  
  @FindBy(xpath="//input[@id='input-firstname']")
  WebElement txtFirstName;
  @FindBy(xpath="//input[@id='input-lastname']")
  WebElement txtLastName;
  @FindBy(xpath="//input[@id='input-email']")
  WebElement txtemail;
  @FindBy(xpath="//input[@id='input-telephone']")
  WebElement txtTelephone;
  @FindBy(xpath="//input[@id='input-password']")
  WebElement txtpassword;
  @FindBy(xpath="//input[@id='input-confirm']")
  WebElement txtConfirmPassword;
  @FindBy(xpath="//input[@name='agree']")
  WebElement chkdPolicy;
  @FindBy(xpath="//input[@value='Continue']")
  WebElement btnContinue;
  @FindBy(xpath="//h1[text()='Your Account Has Been Created!']")
  WebElement msgConfirmation;
  
  public void setFirstName(String fname)
  {
	  txtFirstName.sendKeys(fname);
  }
  public void setLastName(String lname)
  {
	  txtLastName.sendKeys(lname);
  }
  public void setEmail(String email)
  {
	  txtemail.sendKeys(email);
  }
  
  public void setTelephone(String telephone)
  {
	  txtTelephone.sendKeys(telephone);
  }
  public void setPassword(String pwd)
  {
	  txtpassword.sendKeys(pwd);
  }
  public void setConfirmPassword(String pwd)
  {
	  txtConfirmPassword.sendKeys(pwd);
  
  }
  public void setPrivacyPolicy()
  {
	  chkdPolicy.click();
  }
  public void clickContinue()
  {
	  btnContinue.click();
	  
	  //btnContinue.submit();
	  
	 // Actions a = new Actions(driver);
	 // a.moveToElement(btnContinue).click().perform();
	  
	 // JavascriptExecutor js = (JavascriptExecutor)driver;
	 // js.executeScript("arguments[0].click();", btnContinue);
	  
	  // WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	 // wait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();
	  
  }
  public String getConfirmationMsg()
  {
	  try 
	  {
		  return (msgConfirmation.getText());
		  
	  }catch(Exception e)
	  {
		  return(e.getMessage());
	  }
  }
  
 
 
  
}
