package com.epam.training.student_milosz_zuchowski.Task3.filedownload;

import com.epam.training.student_milosz_zuchowski.Task3.BaseTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FileDownloadTest extends BaseTest {

    private File downloadDir;

    @BeforeEach
    void setDownloadFolder() {
        if (driver != null) {
            driver.quit();
        }

        downloadDir = Paths.get(System.getProperty("java.io.tmpdir"), "epam-pdf-download").toFile();
        if (!downloadDir.exists()) {
            downloadDir.mkdirs();
        }

        Map<String, Object> prefs = new HashMap<String, Object>();
        prefs.put("download.default_directory", downloadDir.getAbsolutePath());
        prefs.put("download.prompt_for_download", false);
        prefs.put("plugins.always_open_pdf_externally", true);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @ParameterizedTest
    @CsvSource({"Code_of_Ethical_Conduct.pdf"})
    void userCanDownloadEthicalConductPdf(String fileName) {
        new EpamHomePage(driver)
                .open()
                .acceptCookies()
                .scrollToFooter()
                .downloadEthicalConductPdf();

        File downloaded = DownloadWait.waitUntilComplete(
                downloadDir, fileName, Duration.ofSeconds(30));

        assertTrue(downloaded.exists());
        assertTrue(downloaded.length() > 0);
    }
}
