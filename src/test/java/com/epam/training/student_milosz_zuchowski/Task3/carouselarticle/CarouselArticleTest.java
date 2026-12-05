package com.epam.training.student_milosz_zuchowski.Task3.carouselarticle;

import com.epam.training.student_milosz_zuchowski.Task3.BaseTest;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CarouselArticleTest extends BaseTest {

    @ParameterizedTest
    @CsvSource({"2"})
    void carouselTitleMatchesOpenedArticle(int times) {
        InsightsPage insights = new InsightsHomePage(driver)
                .open()
                .acceptCookies()
                .clickInsights()
                .moveCarouselTimes(times);

        String carouselTitle = insights.getActiveTitle();
        String articleTitle = insights.openReadMore().getHeadingText();

        assertTrue(
                articleTitle.contains(carouselTitle) || carouselTitle.contains(articleTitle),
                "Carousel: " + carouselTitle + " | Article: " + articleTitle
        );
    }
}
