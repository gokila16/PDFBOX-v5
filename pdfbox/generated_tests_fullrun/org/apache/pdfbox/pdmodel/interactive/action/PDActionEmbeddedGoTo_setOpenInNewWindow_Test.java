package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionEmbeddedGoTo;
import org.apache.pdfbox.pdmodel.interactive.action.OpenMode; // Corrected import for OpenMode

public class PDActionEmbeddedGoTo_setOpenInNewWindow_Test {

    @Test
    void setOpenInNewWindow_nullValueRemovesEntry() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setBoolean(COSName.NEW_WINDOW, true);
        
        // Method calls:
        instance.setOpenInNewWindow(null);
        
        // Assertions:
        Assertions.assertFalse(cosObject.containsKey(COSName.NEW_WINDOW));
    }

    @Test
    void setOpenInNewWindow_userPreferenceRemovesEntry() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setBoolean(COSName.NEW_WINDOW, true);
        OpenMode value = OpenMode.USER_PREFERENCE;
        
        // Method calls:
        instance.setOpenInNewWindow(value);
        
        // Assertions:
        Assertions.assertFalse(cosObject.containsKey(COSName.NEW_WINDOW));
    }

    @Test
    void setOpenInNewWindow_sameWindowSetsFalse() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        COSDictionary cosObject = instance.getCOSObject();
        OpenMode value = OpenMode.SAME_WINDOW;
        
        // Method calls:
        instance.setOpenInNewWindow(value);
        
        // Assertions:
        Assertions.assertTrue(cosObject.containsKey(COSName.NEW_WINDOW));
        Assertions.assertFalse(cosObject.getBoolean(COSName.NEW_WINDOW, true));
    }

    @Test
    void setOpenInNewWindow_newWindowSetsTrue() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        COSDictionary cosObject = instance.getCOSObject();
        OpenMode value = OpenMode.NEW_WINDOW;
        
        // Method calls:
        instance.setOpenInNewWindow(value);
        
        // Assertions:
        Assertions.assertTrue(cosObject.containsKey(COSName.NEW_WINDOW));
        Assertions.assertTrue(cosObject.getBoolean(COSName.NEW_WINDOW, false));
    }
}