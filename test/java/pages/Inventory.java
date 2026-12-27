package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Inventory {
    WebDriver driver;
    By xpath1 = By.xpath("//div[text()='Sauce Labs Bike Light']/ancestor::div[@class='inventory_item']//button");
    By xpath2 = By.xpath("//div[text()='Sauce Labs Backpack']/ancestor::div[@class='inventory_item']//button");
    By shoppingcartbadge = By.className("shopping_cart_badge");

    public Inventory(WebDriver driver){
        this.driver = driver;
    }
    public void addItem(){
        driver.findElement(xpath1).click();
        driver.findElement(xpath2).click();
    }
    public String getCartCount(){
        return driver.findElement(shoppingcartbadge).getText();
    }
}
