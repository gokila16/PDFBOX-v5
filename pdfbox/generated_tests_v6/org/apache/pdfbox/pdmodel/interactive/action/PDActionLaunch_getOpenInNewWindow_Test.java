package org.apache.pdfbox.pdmodel.interactive.action;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDActionLaunch_getOpenInNewWindow_Test {

    @Test
    public void testGetOpenInNewWindowReturnsNewWindow() throws IOException {
        PDActionLaunch instance = new PDActionLaunch();
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.NEW_WINDOW, COSBoolean.TRUE);
        instance.setCOSObject(dictionary);
        
        OpenMode result = instance.getOpenInNewWindow();
        Assertions.assertEquals(OpenMode.NEW_WINDOW, result);
    }

    @Test
    public void testGetOpenInNewWindowReturnsSameWindow() throws IOException {
        PDActionLaunch instance = new PDActionLaunch();
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.NEW_WINDOW, COSBoolean.FALSE);
        instance.setCOSObject(dictionary);
        
        OpenMode result = instance.getOpenInNewWindow();
        Assertions.assertEquals(OpenMode.SAME_WINDOW, result);
    }

    @Test
    public void testGetOpenInNewWindowReturnsUserPreference() throws IOException {
        PDActionLaunch instance = new PDActionLaunch();
        COSDictionary dictionary = new COSDictionary();
        instance.setCOSObject(dictionary);
        
        OpenMode result = instance.getOpenInNewWindow();
        Assertions.assertEquals(OpenMode.USER_PREFERENCE, result);
    }
}