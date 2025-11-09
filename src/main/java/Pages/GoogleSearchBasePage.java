package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GoogleSearchBasePage {
    WebDriver driver = null;

    By searchTextbox = By.id("APjFqb");
    By searchButton = By.name("btnK");

    public GoogleSearchBasePage(WebDriver driver){
        this.driver = driver;
    }
    public void setSearchTextbox(String text){
        driver.findElement(searchTextbox).sendKeys(text);
    }
    public void selectSearchButton(){
        driver.findElement(searchButton).click();
    }
}
