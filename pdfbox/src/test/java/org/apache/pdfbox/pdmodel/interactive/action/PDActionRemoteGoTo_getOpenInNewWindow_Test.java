package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionRemoteGoTo;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionRemoteGoTo.OpenMode;

public class PDActionRemoteGoTo_getOpenInNewWindow_Test {

    @Test
    public void testOpenModeNewWindow() throws Exception {
        // Setup:
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary dictionary = instance.getCOSObject();
        COSName cosNameNewWindow = COSName.NEW_WINDOW;
        COSBoolean cosBooleanTrue = COSBoolean.TRUE;
        dictionary.setItem(cosNameNewWindow, cosBooleanTrue);

        // Method calls:
        OpenMode result = instance.getOpenInNewWindow();

        // Assertions:
        assertEquals(OpenMode.NEW_WINDOW, result);
    }

    @Test
    public void testOpenModeSameWindow() throws Exception {
        // Setup:
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary dictionary = instance.getCOSObject();
        COSName cosNameNewWindow = COSName.NEW_WINDOW;
        COSBoolean cosBooleanFalse = COSBoolean.FALSE;
        dictionary.setItem(cosNameNewWindow, cosBooleanFalse);

        // Method calls:
        OpenMode result = instance.getOpenInNewWindow();

        // Assertions:
        assertEquals(OpenMode.SAME_WINDOW, result);
    }

    @Test
    public void testOpenModeUserPreference_NoEntry() throws Exception {
        // Setup:
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        // The dictionary is initially empty or does not contain COSName.NEW_WINDOW;

        // Method calls:
        OpenMode result = instance.getOpenInNewWindow();

        // Assertions:
        assertEquals(OpenMode.USER_PREFERENCE, result);
    }

    @Test
    public void testOpenModeUserPreference_NonBooleanEntry() throws Exception {
        // Setup:
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary dictionary = instance.getCOSObject();
        COSName cosNameNewWindow = COSName.NEW_WINDOW;
        // Use a non-COSBoolean object, e.g., a COSDictionary
        COSDictionary nonBooleanObject = new COSDictionary();
        dictionary.setItem(cosNameNewWindow, nonBooleanObject);

        // Method calls:
        OpenMode result = instance.getOpenInNewWindow();

        // Assertions:
        assertEquals(OpenMode.USER_PREFERENCE, result);
    }
}