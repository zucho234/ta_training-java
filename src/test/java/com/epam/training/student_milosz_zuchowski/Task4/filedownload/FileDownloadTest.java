package com.epam.training.student_milosz_zuchowski.Task4.filedownload;

import com.epam.training.student_milosz_zuchowski.Task4.BaseTest;
import com.epam.training.student_milosz_zuchowski.Task4.config.ConfigurationManager;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.File;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FileDownloadTest extends BaseTest {

    @ParameterizedTest
    @CsvSource({"Code_of_Ethical_Conduct.pdf"})
    void userCanDownloadEthicalConductPdf(String fileName) {
        File downloadDir = ConfigurationManager.getInstance().getDownloadDir();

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
