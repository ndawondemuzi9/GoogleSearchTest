import Pages.GoogleSearchPage;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchTest {

    public static void main(String[] arg){
        googleSearch();

    }
    public   static WebDriver driver = null;
    public static void googleSearch(){

        driver = new ChromeDriver();
        driver.get("https://www.google.com/");

        System.out.println("Send keys");
        GoogleSearchPage.textboxSearch(driver).sendKeys("Automation step by step");

        System.out.println("Select Search");
        GoogleSearchPage.searchButton(driver).sendKeys(Keys.RETURN);
        driver.close();
        System.out.println("Successful");

    }
}
