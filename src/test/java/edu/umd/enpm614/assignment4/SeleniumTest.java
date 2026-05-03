package edu.umd.enpm614.assignment4;

import java.io.File;
import java.util.Objects;

public class SeleniumTest {
    /* **************************************************************************
     * ********   This is a helper class DO NOT change code in here    **********
     * **************************************************************************/

    public static void setUpWebDriver(String resource) {
        ClassLoader classLoader = SeleniumTest.class.getClassLoader();

        String os = System.getProperty("os.name").toLowerCase();
        boolean isWindows = os.contains("win");

        // Normalize driver name based on OS
        String normalizedResource = isWindows
                ? ensureExe(resource)
                : stripExe(resource);

        // Try normalized name first
        try {
            setDriverProperty(classLoader, normalizedResource);
            return;
        } catch (NullPointerException ignored) {
            // Fall back to original resource
        }

        // Final fallback
        setDriverProperty(classLoader, resource);
    }

    private static void setDriverProperty(ClassLoader classLoader, String resource) {
        File file = new File(Objects.requireNonNull(
                classLoader.getResource(resource),
                resource + " not found."
        ).getFile());

        System.setProperty("webdriver.chrome.driver", file.getAbsolutePath());
    }

    private static String stripExe(String resource) {
        return resource.endsWith(".exe")
                ? resource.substring(0, resource.length() - 4)
                : resource;
    }

    private static String ensureExe(String resource) {
        return resource.endsWith(".exe")
                ? resource
                : resource + ".exe";
    }
}
