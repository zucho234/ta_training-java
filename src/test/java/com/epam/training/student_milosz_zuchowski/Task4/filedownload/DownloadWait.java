package com.epam.training.student_milosz_zuchowski.Task4.filedownload;

import java.io.File;
import java.time.Duration;
import java.time.Instant;

public final class DownloadWait {

    private DownloadWait() {}

    public static File waitUntilComplete(File folder, String fileName, Duration timeout) {
        Instant end = Instant.now().plus(timeout);
        File file = new File(folder, fileName);

        while (Instant.now().isBefore(end)) {
            File crdownload = new File(folder, fileName + ".crdownload");
            File tmp = new File(folder, fileName + ".tmp");

            if (file.exists() && file.length() > 0 && !crdownload.exists() && !tmp.exists()) {
                return file;
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Download wait interrupted", e);
            }
        }
        throw new IllegalStateException("File not downloaded in time: " + file.getAbsolutePath());
    }
}

