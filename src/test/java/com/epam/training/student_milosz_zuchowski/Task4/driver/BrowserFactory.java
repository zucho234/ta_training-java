package com.epam.training.student_milosz_zuchowski.Task4.driver;

import com.epam.training.student_milosz_zuchowski.Task4.config.ConfigurationManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public final class BrowserFactory {

    private BrowserFactory() {}

    public static WebDriver createDriver() {
        ConfigurationManager config = ConfigurationManager.getInstance();
        File downloadDir = config.getDownloadDir();
        if (!downloadDir.exists()) {
            downloadDir.mkdirs();
        }

        WebDriver driver;
        String browser = config.getBrowser();
        switch (browser) {
            case "chrome":
                driver = new ChromeDriver(chromeOptions(config, downloadDir));
                break;
            case "firefox":
                driver = new FirefoxDriver(firefoxOptions(config, downloadDir));
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + config.getBrowser());
        }

        if ( config.isHeadless() ) {
            driver.manage().window().setSize(new Dimension(config.getWindowWidth(), config.getWindowHeight()));
        } else {
            driver.manage().window().maximize();
        }
        return driver;
    }

    private static ChromeOptions chromeOptions(ConfigurationManager config, File downloadDir) {
        ChromeOptions options = new ChromeOptions();
        if (config.isHeadless()) {
            options.addArguments("--headless=new");
        }

        Map<String, Object> prefs = new HashMap<String, Object>();
        prefs.put("download.default_directory", downloadDir.getAbsolutePath());
        prefs.put("download.prompt_for_download", false);
        prefs.put("plugins.always_open_pdf_externally", true);
        options.setExperimentalOption("prefs", prefs);
        return options;
    }

    private static FirefoxOptions firefoxOptions(ConfigurationManager config, File downloadDir) {
        FirefoxOptions options = new FirefoxOptions();
        if (config.isHeadless()) {
            options.addArguments("-headless");
        }

        FirefoxProfile profile = new FirefoxProfile();
        profile.setPreference("browser.download.folderList", 2);
        profile.setPreference("browser.download.dir", downloadDir.getAbsolutePath());
        profile.setPreference("browser.helperApps.neverAsk.saveToDisk", "application/pdf");
        profile.setPreference("pdfjs.disabled", true);
        options.setProfile(profile);
        return options;
    }
}
