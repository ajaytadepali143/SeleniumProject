package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public  class Login{
    WebDriver driver;
    By username = By.id("user-name");
    By password = By.id("password");
    By button = By.id("login-button");

    public  Login(WebDriver driver){
        this.driver = driver;
    }
    public void login(String user,String pass){
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(button).click();
    }
}