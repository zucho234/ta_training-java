package com.epam.training.student_milosz_zuchowski.Task4;

import com.epam.training.student_milosz_zuchowski.Task4.config.ConfigurationManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.time.Duration;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected static final Logger log = LogManager.getLogger(BasePage.class);

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        int seconds = ConfigurationManager.getInstance().getExplicitWaitTimeout();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        PageFactory.initElements(driver, this);
    }

    protected void click(WebElement element) {
        WebElement ready = wait.until(ExpectedConditions.elementToBeClickable(element));
        log.info("Click {}", describe(ready));
        ready.click();
    }

    protected void clickJs(WebElement element) {
        WebElement ready = wait.until(ExpectedConditions.visibilityOf(element));
        log.info("JS click {}", describe(ready));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", ready);
    }

    protected void type(WebElement element, String text) {
        WebElement ready = wait.until(ExpectedConditions.visibilityOf(element));
        log.info("Type '{}' into {}", text, describe(ready));
        ready.sendKeys(text);
    }

    protected String textOf(WebElement element) {
        WebElement ready = wait.until(ExpectedConditions.visibilityOf(element));
        String text = ready.getText();
        log.info("Text of {}: '{}'", describe(ready), text);
        return text;
    }

    protected void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    private String describe(WebElement element) {
        try {
            String id = element.getAttribute("id");
            if (id != null && !id.isEmpty()) {
                return "#" + id;
            }
            return element.getTagName();
        } catch (Exception e) {
            return element.toString();
        }
    }

}
