import Pages.GoogleSearchBasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class GoogleSearchPagseTestNG {

    private static WebDriver driver = null;

    @BeforeTest
    public void setUp(){
        driver = new ChromeDriver();
        driver.get("https://www.google.com/");
    }
    @Test
    public static void googleSearchTest(){

        GoogleSearchBasePage searchPageObject = new GoogleSearchBasePage(driver);
        searchPageObject.setSearchTextbox("Truteq");
        searchPageObject.selectSearchButton();
    }

    @AfterTest
    public void tearDownTest(){
        driver.close();
        driver.quit();
        System.out.println("Test ran complete");
    }



}
