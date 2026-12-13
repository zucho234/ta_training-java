package com.epam.training.student_milosz_zuchowski.Task4.config;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigurationManager {

    private static final String FILE_NAME = "config.properties";
    private static final ConfigurationManager INSTANCE = new ConfigurationManager();

    private final Properties properties = new Properties();

    private ConfigurationManager() {
        try (InputStream in = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream(FILE_NAME)) {
            if (in == null) {
                throw new IllegalStateException(FILE_NAME + " not found on classpath (src/test/resources)");
            }
            properties.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot load " + FILE_NAME, e);
        }
    }

    public static ConfigurationManager getInstance() {
        return INSTANCE;
    }

    public String getBrowser() {
        String fromCli = System.getProperty("browser");
        if (fromCli != null && !fromCli.trim().isEmpty()) {
            return fromCli.trim().toLowerCase();
        }
        return required("browser").toLowerCase();
    }

    public boolean isHeadless() {
        return Boolean.parseBoolean(required("headless"));
    }

    public int getExplicitWaitTimeout() {
        return Integer.parseInt(required("explicit.wait.seconds"));
    }

    public int getWindowWidth() {
        return Integer.parseInt(required("window.width"));
    }

    public int getWindowHeight() {
        return Integer.parseInt(required("window.height"));
    }

    public File getDownloadDir() {
        return toProjectFile(required("download.dir"));
    }

    public File getScreenshotDir() {
        return toProjectFile(required("screenshot.dir"));
    }

    public String getEpamUrl() {
        return required("epam.url");
    }

    public String getDynamicLoadingUrl() {
        return required("dynamic.loading.url");
    }

    private String required(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException("Missing config key: " + key);
        }
        return value.trim();
    }

    private File toProjectFile(String relativePath) {
        return new File(System.getProperty("user.dir"), relativePath);
    }
}
