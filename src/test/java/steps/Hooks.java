package steps;

import com.codeborne.selenide.Configuration;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class Hooks {

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--start-maximized");

        Configuration.browser = "chrome";
        Configuration.browserCapabilities = options;
        Configuration.timeout = 8000;
        Configuration.browserSize = "1920x1080";
        Configuration.baseUrl = "";
    }

    @After
    public void tearDown() {
        closeWebDriver();
    }
}
