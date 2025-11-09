import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExtentReportDemo {

    static WebDriver driver = null;
    public static void main(String[] args) {

        ExtentSparkReporter spark = new ExtentSparkReporter("Spark.html");
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);
        ExtentTest test1 = extent.createTest("Google search validation");

        test1.log(Status.INFO,"Opening google chrome");
        driver = new ChromeDriver();
        driver.get("https://www.google.com/");
        test1.pass("Navigated to google.com");

        driver.findElement(By.name("q")).sendKeys("Truteq");
        test1.pass("Entered text in search box");

        driver.findElement(By.name("btnK")).sendKeys(Keys.RETURN);
        test1.pass("Search button selected");

        driver.close();
        test1.pass("test 1 passed");
        extent.flush();

    }
}
