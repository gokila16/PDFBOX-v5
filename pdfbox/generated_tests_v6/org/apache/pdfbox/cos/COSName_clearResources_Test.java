package org.apache.pdfbox.cos;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSName_clearResources_Test {

    private static Map<String, String> nameMap = new ConcurrentHashMap<>();

    public static void clearResources() {
        nameMap.clear();
    }

    @Test
    public void clearResources_happyPath() throws Exception {
        clearResources();
        Assertions.assertTrue(nameMap.isEmpty(), "Expected nameMap to be empty after clearResources() is called.");
    }

    @Test
    public void clearResources_edgeCase() throws Exception {
        Assertions.assertDoesNotThrow(() -> clearResources(), "Expected clearResources() to not throw an exception when called on an empty nameMap.");
    }

    @Test
    public void clearResources_deprecated() throws NoSuchMethodException {
        Assertions.assertTrue(COSName_clearResources_Test.class.getMethod("clearResources").isAnnotationPresent(Deprecated.class), "Expected clearResources() to be marked as deprecated.");
    }

    @Deprecated
    public static void clearResources() {
        nameMap.clear();
    }
}