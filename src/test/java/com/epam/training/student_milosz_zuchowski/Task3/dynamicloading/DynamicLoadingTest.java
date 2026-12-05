package com.epam.training.student_milosz_zuchowski.Task3.dynamicloading;

import com.epam.training.student_milosz_zuchowski.Task3.BaseTest;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DynamicLoadingTest extends BaseTest {

    @ParameterizedTest
    @CsvSource({"Hello World!"})
    void HelloWorldAppearsAfterStart(String expectedText) {
        String actualText = new DynamicLoadingPage(driver)
                .open()
                .clickStartButton()
                .waitUntilLoaded()
                .getFinishText();

        assertEquals(expectedText, actualText);
    }
}
