package testCases;

import org.apache.logging.log4j.Logger;

//import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

//import com.beust.jcommander.Parameter;


public class BaseTest {

	public static WebDriver driver;
    public Logger logger;
    public Properties p;	

    @BeforeClass(groups={"sanity", "regression", "master"})
    @Parameters("browser")
    public void setup(String browser) throws Exception {

        // load config file
        FileReader fr = new FileReader("./src/test/resources/config.properties");
        p = new Properties();
        p.load(fr);

        logger = LogManager.getLogger(this.getClass());

        String env = p.getProperty("execution_env");

        // ===== REMOTE (GRID) =====
        if (env.equalsIgnoreCase("remote")) {

            logger.info("Running on GRID");

            MutableCapabilities cap = new MutableCapabilities();

            // set browser
            if (browser.equalsIgnoreCase("chrome")) {
                cap.setCapability("browserName", "chrome");
            } 
            else if (browser.equalsIgnoreCase("edge")) {
                cap.setCapability("browserName", "MicrosoftEdge");
            }

            // create remote driver
            driver = new RemoteWebDriver(
                    new java.net.URL("http://localhost:4444"),
                    cap
            );

        } 
        // ===== LOCAL =====
        else {

            logger.info("Running on LOCAL");

            if (browser.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
            } 
            else if (browser.equalsIgnoreCase("edge")) {
                driver = new EdgeDriver();
            } 
            else {
                System.out.println("Browser not found");
                return;
            }
        }

        driver.manage().window().maximize();
        driver.get("https://tutorialsninja.com/demo/");
    }
    
    
    
    
    public String captureScreen(String testName) throws IOException {

        String timeStamp = new java.text.SimpleDateFormat("yyyyMMddhhmmss").format(new java.util.Date());

        TakesScreenshot ts = (TakesScreenshot) driver;
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);

        String targetFilePath = System.getProperty("user.dir") + "/screenshots/" + testName + "_" + timeStamp + ".png";

        File targetFile = new File(targetFilePath);
        FileUtils.copyFile(sourceFile, targetFile);

        return targetFilePath;
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }
    
 
}