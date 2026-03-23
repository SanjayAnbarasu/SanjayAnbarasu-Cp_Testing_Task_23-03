package TestTask;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageTask {
    WebDriver dr;
    private By fname = By.name("customer[first_name]");
    private By lname = By.name("customer[last_name]");
    private By emailid = By.name("customer[email]");
    private By pwd = By.name("customer[password]");
    private By button  = By.name("Create");

    public LoginPageTask(WebDriver dr) {
        this.dr = dr;
    }

    public void firstname(String firstNameValue) throws InterruptedException {
        dr.findElement(fname).sendKeys(firstNameValue);
        Thread.sleep(3000);
    }

    public void lastname(String lastNameValue) throws InterruptedException {
        dr.findElement(lname).sendKeys(lastNameValue);
        Thread.sleep(3000);

    }

    public void emailtask(String email) throws InterruptedException {
        dr.findElement(emailid).sendKeys(email);
        Thread.sleep(1000);

    }

    public void taskpassword(String passwordValue) throws InterruptedException {
        dr.findElement(pwd).sendKeys(passwordValue);
        Thread.sleep(1000);

    }
    public void clickbutton() {
    	dr.findElement(button).click();
		
	}

}

