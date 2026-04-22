package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionRemoteGoTo;
import org.apache.pdfbox.pdmodel.interactive.action.OpenMode; // Corrected import path for OpenMode

public class PDActionRemoteGoTo_getOpenInNewWindow_Test {

    @Test
    public void getOpenInNewWindow_newWindowTrue() throws Exception {
        // Scenario: Verifies that OpenMode.NEW_WINDOW is returned when the NEW_WINDOW entry is COSBoolean.TRUE.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary dictionary = instance.getCOSObject();
        dictionary.setItem(COSName.NEW_WINDOW, COSBoolean.TRUE);
        // Method calls:
        OpenMode result = instance.getOpenInNewWindow();
        // Assertions:
        Assertions.assertEquals(OpenMode.NEW_WINDOW, result); // Corrected reference to OpenMode
    }

    @Test
    public void getOpenInNewWindow_newWindowFalse() throws Exception {
        // Scenario: Verifies that OpenMode.SAME_WINDOW is returned when the NEW_WINDOW entry is COSBoolean.FALSE.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup:
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary dictionary = instance.getCOSObject();
        dictionary.setItem(COSName.NEW_WINDOW, COSBoolean.FALSE);
        // Method calls:
        OpenMode result = instance.getOpenInNewWindow();
        // Assertions:
        Assertions.assertEquals(OpenMode.SAME_WINDOW, result); // Corrected reference to OpenMode
    }

    @Test
    public void getOpenInNewWindow_newWindowNotPresent() throws Exception {
        // Scenario: Verifies that OpenMode.USER_PREFERENCE is returned when the NEW_WINDOW entry is not present in the dictionary.
        // Covers branches: Branch 1 (false)
        // Setup:
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        // The dictionary associated with PDActionRemoteGoTo is assumed to be empty or not contain COSName.NEW_WINDOW by default.
        // Method calls:
        OpenMode result = instance.getOpenInNewWindow();
        // Assertions:
        Assertions.assertEquals(OpenMode.USER_PREFERENCE, result); // Corrected reference to OpenMode
    }
}