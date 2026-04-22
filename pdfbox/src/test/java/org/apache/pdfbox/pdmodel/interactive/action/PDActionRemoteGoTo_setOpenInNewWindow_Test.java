package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDActionRemoteGoTo_setOpenInNewWindow_Test {

    // Assuming OpenMode enum is available in the same package or imported implicitly
    // and has at least USER_PREFERENCE, SAME_WINDOW, NEW_WINDOW, and one more for default.
    // For compilation purposes, we assume its existence and structure as implied by the test plan.
    // Example mental model for OpenMode:
    // public enum OpenMode { USER_PREFERENCE, SAME_WINDOW, NEW_WINDOW, UNHANDLED_MODE }

    @Test
    public void setOpenInNewWindow_nullValueRemovesItem() throws Exception {
        // Setup:
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setBoolean(COSName.NEW_WINDOW, true); // Pre-set to ensure removal
        OpenMode value = null;

        // Method calls:
        instance.setOpenInNewWindow(value);

        // Assertions:
        COSBase result = cosObject.getItem(COSName.NEW_WINDOW);
        Assertions.assertNull(result);
    }

    @Test
    public void setOpenInNewWindow_userPreferenceRemovesItem() throws Exception {
        // Setup:
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setBoolean(COSName.NEW_WINDOW, true); // Pre-set to ensure removal
        // Assuming OpenMode.values()[0] corresponds to OpenMode.USER_PREFERENCE
        OpenMode value = OpenMode.values()[0];

        // Method calls:
        instance.setOpenInNewWindow(value);

        // Assertions:
        COSBase result = cosObject.getItem(COSName.NEW_WINDOW);
        Assertions.assertNull(result);
    }

    @Test
    public void setOpenInNewWindow_sameWindowSetsFalse() throws Exception {
        // Setup:
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setBoolean(COSName.NEW_WINDOW, true); // Pre-set to ensure change
        // Assuming OpenMode.values()[1] corresponds to OpenMode.SAME_WINDOW
        OpenMode value = OpenMode.values()[1];

        // Method calls:
        instance.setOpenInNewWindow(value);

        // Assertions:
        boolean result = cosObject.getBoolean(COSName.NEW_WINDOW, true); // Default value doesn't matter if key exists
        Assertions.assertFalse(result);
    }

    @Test
    public void setOpenInNewWindow_newWindowSetsTrue() throws Exception {
        // Setup:
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setBoolean(COSName.NEW_WINDOW, false); // Pre-set to ensure change
        // Assuming OpenMode.values()[2] corresponds to OpenMode.NEW_WINDOW
        OpenMode value = OpenMode.values()[2];

        // Method calls:
        instance.setOpenInNewWindow(value);

        // Assertions:
        boolean result = cosObject.getBoolean(COSName.NEW_WINDOW, false); // Default value doesn't matter if key exists
        Assertions.assertTrue(result);
    }
}