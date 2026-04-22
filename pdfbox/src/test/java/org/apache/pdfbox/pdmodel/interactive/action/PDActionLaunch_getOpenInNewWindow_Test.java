package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.*;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionLaunch;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionLaunch.OpenMode;

public class PDActionLaunch_getOpenInNewWindow_Test {

    @Test
    void getOpenInNewWindow_newWindowTrue() throws Exception {
        // Setup:
        PDActionLaunch instance = new PDActionLaunch();
        COSDictionary dictionary = instance.getCOSObject();
        COSBoolean trueBoolean = new COSBoolean(true);
        dictionary.put(COSName.NEW_WINDOW, trueBoolean);
        // Method calls:
        OpenMode result = instance.getOpenInNewWindow();
        // Assertions:
        assertEquals(OpenMode.NEW_WINDOW, result);
    }

    @Test
    void getOpenInNewWindow_newWindowFalse() throws Exception {
        // Setup:
        PDActionLaunch instance = new PDActionLaunch();
        COSDictionary dictionary = instance.getCOSObject();
        COSBoolean falseBoolean = new COSBoolean(false);
        dictionary.put(COSName.NEW_WINDOW, falseBoolean);
        // Method calls:
        OpenMode result = instance.getOpenInNewWindow();
        // Assertions:
        assertEquals(OpenMode.SAME_WINDOW, result);
    }

    @Test
    void getOpenInNewWindow_newWindowNotPresent() throws Exception {
        // Setup:
        PDActionLaunch instance = new PDActionLaunch();
        // Assuming the default constructor of PDActionLaunch results in a dictionary
        // that does not contain COSName.NEW_WINDOW by default.
        // Method calls:
        OpenMode result = instance.getOpenInNewWindow();
        // Assertions:
        assertEquals(OpenMode.USER_PREFERENCE, result);
    }

    @Test
    void getOpenInNewWindow_newWindowNotBoolean() throws Exception {
        // Setup:
        PDActionLaunch instance = new PDActionLaunch();
        COSDictionary dictionary = instance.getCOSObject();
        COSString nonBoolean = new COSString("some value");
        dictionary.put(COSName.NEW_WINDOW, nonBoolean);
        // Method calls:
        OpenMode result = instance.getOpenInNewWindow();
        // Assertions:
        assertEquals(OpenMode.USER_PREFERENCE, result);
    }
}