package com.epam.training.student_milosz_zuchowski.Task3.locators;

import com.epam.training.student_milosz_zuchowski.Task3.BaseTest;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LocatorsTest extends BaseTest {

    @ParameterizedTest
    @CsvSource({"Java"})
    void userCanSearchForAJob(String keyword) {
        JobPage jobPage = new HomePage(driver)
                .open()
                .acceptCookies()
                .goToCareers()
                .startSearch()
                .typeKeyword(keyword)
                .submitSearch()
                .openFirstJob();

        assertTrue(jobPage.getHeadingText().contains(keyword)
                || jobPage.getPageText().contains(keyword)
        );
    }
}
