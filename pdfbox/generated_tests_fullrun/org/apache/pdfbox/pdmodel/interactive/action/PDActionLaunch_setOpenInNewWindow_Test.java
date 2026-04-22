package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionLaunch;
import org.apache.pdfbox.pdmodel.interactive.action.OpenMode;

public class PDActionLaunch_setOpenInNewWindow_Test {

    @Test
    void setOpenInNewWindow_nullValueRemovesEntry() throws Exception {
        // Setup: PDActionLaunch instance = new PDActionLaunch();
        PDActionLaunch instance = new PDActionLaunch();

        // Method calls: instance.setOpenInNewWindow(null);
        instance.setOpenInNewWindow(null);

        // Assertions:
        // COSDictionary cosObject = instance.getCOSObject();
        COSDictionary cosObject = instance.getCOSObject();
        // Assertions.assertFalse(cosObject.containsKey(COSName.NEW_WINDOW));
        Assertions.assertFalse(cosObject.containsKey(COSName.NEW_WINDOW));
    }

    @Test
    void setOpenInNewWindow_userPreferenceRemovesEntry() throws Exception {
        // Setup: PDActionLaunch instance = new PDActionLaunch();
        PDActionLaunch instance = new PDActionLaunch();

        // Method calls: instance.setOpenInNewWindow(OpenMode.USER_PREFERENCE);
        instance.setOpenInNewWindow(OpenMode.USER_PREFERENCE);

        // Assertions:
        // COSDictionary cosObject = instance.getCOSObject();
        COSDictionary cosObject = instance.getCOSObject();
        // Assertions.assertFalse(cosObject.containsKey(COSName.NEW_WINDOW));
        Assertions.assertFalse(cosObject.containsKey(COSName.NEW_WINDOW));
    }

    @Test
    void setOpenInNewWindow_sameWindowSetsFalse() throws Exception {
        // Setup: PDActionLaunch instance = new PDActionLaunch();
        PDActionLaunch instance = new PDActionLaunch();

        // Method calls: instance.setOpenInNewWindow(OpenMode.SAME_WINDOW);
        instance.setOpenInNewWindow(OpenMode.SAME_WINDOW);

        // Assertions:
        // COSDictionary cosObject = instance.getCOSObject();
        COSDictionary cosObject = instance.getCOSObject();
        // Assertions.assertTrue(cosObject.containsKey(COSName.NEW_WINDOW));
        Assertions.assertTrue(cosObject.containsKey(COSName.NEW_WINDOW));
        // Assertions.assertFalse(cosObject.getBoolean(COSName.NEW_WINDOW));
        Assertions.assertFalse(cosObject.getBoolean(COSName.NEW_WINDOW, false));
    }

    @Test
    void setOpenInNewWindow_newWindowSetsTrue() throws Exception {
        // Setup: PDActionLaunch instance = new PDActionLaunch();
        PDActionLaunch instance = new PDActionLaunch();

        // Method calls: instance.setOpenInNewWindow(OpenMode.NEW_WINDOW);
        instance.setOpenInNewWindow(OpenMode.NEW_WINDOW);

        // Assertions:
        // COSDictionary cosObject = instance.getCOSObject();
        COSDictionary cosObject = instance.getCOSObject();
        // Assertions.assertTrue(cosObject.containsKey(COSName.NEW_WINDOW));
        Assertions.assertTrue(cosObject.containsKey(COSName.NEW_WINDOW));
        // Assertions.assertTrue(cosObject.getBoolean(COSName.NEW_WINDOW));
        Assertions.assertTrue(cosObject.getBoolean(COSName.NEW_WINDOW, false));
    }
}