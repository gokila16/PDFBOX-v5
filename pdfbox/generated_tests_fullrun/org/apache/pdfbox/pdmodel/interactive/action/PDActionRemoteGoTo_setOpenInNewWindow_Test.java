package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBoolean;

public class PDActionRemoteGoTo_setOpenInNewWindow_Test {

    // Assuming OpenMode enum exists and is accessible, e.g., in the same package or a common PDFBox package.
    // Assuming PDActionRemoteGoTo class exists and is accessible, extending a class that provides getCOSObject().

    @Test
    void setOpenInNewWindow_nullValue_removesItem() throws Exception {
        // Setup:
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setBoolean(COSName.NEW_WINDOW, true); // Ensure the item is present initially

        // Method calls:
        instance.setOpenInNewWindow((OpenMode) null);

        // Assertions:
        Assertions.assertFalse(cosObject.containsKey(COSName.NEW_WINDOW));
    }

    @Test
    void setOpenInNewWindow_userPreference_removesItem() throws Exception {
        // Setup:
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setBoolean(COSName.NEW_WINDOW, true); // Ensure the item is present initially
        OpenMode value = OpenMode.values()[0]; // Assuming USER_PREFERENCE is at index 0

        // Method calls:
        instance.setOpenInNewWindow(value);

        // Assertions:
        Assertions.assertFalse(cosObject.containsKey(COSName.NEW_WINDOW));
    }

    @Test
    void setOpenInNewWindow_sameWindow_setsBooleanFalse() throws Exception {
        // Setup:
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary cosObject = instance.getCOSObject();
        OpenMode value = OpenMode.values()[1]; // Assuming SAME_WINDOW is at index 1

        // Method calls:
        instance.setOpenInNewWindow(value);

        // Assertions:
        Assertions.assertTrue(cosObject.containsKey(COSName.NEW_WINDOW));
        Assertions.assertFalse(cosObject.getBoolean(COSName.NEW_WINDOW, false));
    }

    @Test
    void setOpenInNewWindow_newWindow_setsBooleanTrue() throws Exception {
        // Setup:
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary cosObject = instance.getCOSObject();
        OpenMode value = OpenMode.values()[2]; // Assuming NEW_WINDOW is at index 2

        // Method calls:
        instance.setOpenInNewWindow(value);

        // Assertions:
        Assertions.assertTrue(cosObject.containsKey(COSName.NEW_WINDOW));
        Assertions.assertTrue(cosObject.getBoolean(COSName.NEW_WINDOW, false));
    }
}