import Pages.GoogleSearchBasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchPagseTest {

    private static WebDriver driver = null;
    public static void main(String[] args) {
    googleSearchTest();
    }
    public static void googleSearchTest(){

        driver = new ChromeDriver();
        GoogleSearchBasePage searchPageObject = new GoogleSearchBasePage(driver);
        driver.get("https://www.google.com/");
        searchPageObject.setSearchTextbox("Truteq");
        searchPageObject.selectSearchButton();
        driver.close();
    }


}
