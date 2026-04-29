package org.apache.maven.wrapper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;

/**
 * Downloads the Maven Wrapper JAR so the project can run even when Maven
 * isn't installed globally.
 */
public class MavenWrapperDownloader {
    public static void main(String[] args) throws Exception {
        File baseDir = new File(args[0]).getParentFile();
        File wrapperJar = new File(baseDir, ".mvn/wrapper/maven-wrapper.jar");

        if (wrapperJar.exists()) {
            System.out.println("maven-wrapper.jar already exists: " + wrapperJar.getAbsolutePath());
            return;
        }

        URL wrapperUrl = new URL(args[1]);
        System.out.println("Downloading Maven wrapper jar from: " + wrapperUrl);

        try (InputStream in = wrapperUrl.openStream();
             FileOutputStream fos = new FileOutputStream(wrapperJar)) {
            byte[] buffer = new byte[8192];
            int read;
            while ((read = in.read(buffer)) != -1) {
                fos.write(buffer, 0, read);
            }
        }

        System.out.println("Downloaded Maven wrapper jar to: " + wrapperJar.getAbsolutePath());
    }
}

