package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
	
	WebDriver driver;

    public RegisterPage(WebDriver driver) {

        this.driver = driver;

    }
    
    
    By firstName = By.id("input-firstname");
    By lastName = By.id("input-lastname");
    By email1 = By.id("input-email");
    By telephone1 = By.id("input-telephone");
    
    
    
    public void enterFirstName(String fname) {
        driver.findElement(firstName).sendKeys(fname);
        

    }
    
    public void enterLastName(String lname) {
        driver.findElement(lastName).sendKeys(lname);

    }
    
    public void enterEmail(String email) {
        driver.findElement(email1).sendKeys(email);

}
    
    public void enterTelephone(String telephone) {
        driver.findElement(telephone1).sendKeys(telephone);
}
}
