package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionEmbeddedGoTo;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionGoTo.OpenMode;

public class PDActionEmbeddedGoTo_setOpenInNewWindow_Test {

    @Test
    void setOpenInNewWindow_nullValueRemovesEntry() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        COSDictionary dictionary = instance.getCOSObject();
        dictionary.setBoolean(COSName.NEW_WINDOW, true);
        // Method calls:
        instance.setOpenInNewWindow(null);
        // Assertions:
        assertFalse(dictionary.containsKey(COSName.NEW_WINDOW));
    }

    @Test
    void setOpenInNewWindow_userPreferenceRemovesEntry() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        COSDictionary dictionary = instance.getCOSObject();
        dictionary.setBoolean(COSName.NEW_WINDOW, true);
        OpenMode value = OpenMode.values()[0]; // Assuming OpenMode.USER_PREFERENCE is at index 0
        // Method calls:
        instance.setOpenInNewWindow(value);
        // Assertions:
        assertFalse(dictionary.containsKey(COSName.NEW_WINDOW));
    }

    @Test
    void setOpenInNewWindow_sameWindowSetsFalse() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        COSDictionary dictionary = instance.getCOSObject();
        dictionary.setBoolean(COSName.NEW_WINDOW, true);
        OpenMode value = OpenMode.values()[1]; // Assuming OpenMode.SAME_WINDOW is at index 1
        // Method calls:
        instance.setOpenInNewWindow(value);
        // Assertions:
        assertFalse(dictionary.getBoolean(COSName.NEW_WINDOW, true));
    }

    @Test
    void setOpenInNewWindow_newWindowSetsTrue() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        COSDictionary dictionary = instance.getCOSObject();
        dictionary.setBoolean(COSName.NEW_WINDOW, false);
        OpenMode value = OpenMode.values()[2]; // Assuming OpenMode.NEW_WINDOW is at index 2
        // Method calls:
        instance.setOpenInNewWindow(value);
        // Assertions:
        assertTrue(dictionary.getBoolean(COSName.NEW_WINDOW, false));
    }

    @Test
    void setOpenInNewWindow_unhandledEnumValueNoChange() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        COSDictionary dictionary = instance.getCOSObject();
        dictionary.setBoolean(COSName.NEW_WINDOW, true);
        OpenMode value = OpenMode.values()[3]; // Assuming an unhandled enum value exists at index 3
        // Method calls:
        instance.setOpenInNewWindow(value);
        // Assertions:
        assertTrue(dictionary.getBoolean(COSName.NEW_WINDOW, false));
    }
}