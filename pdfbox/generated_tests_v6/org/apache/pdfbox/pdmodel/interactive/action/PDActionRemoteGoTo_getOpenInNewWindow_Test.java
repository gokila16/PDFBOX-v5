package org.apache.pdfbox.pdmodel.interactive.action;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDActionRemoteGoTo_getOpenInNewWindow_Test {

    @Test
    public void testGetOpenInNewWindowReturnsNewWindow() throws IOException {
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.NEW_WINDOW, COSBoolean.TRUE); // Use the public static TRUE constant
        instance.setCOSObject(dictionary); // Assuming a method to set the COSObject exists
        Assertions.assertEquals(OpenMode.NEW_WINDOW, instance.getOpenInNewWindow());
    }

    @Test
    public void testGetOpenInNewWindowReturnsSameWindow() throws IOException {
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.NEW_WINDOW, COSBoolean.FALSE); // Use the public static FALSE constant
        instance.setCOSObject(dictionary); // Assuming a method to set the COSObject exists
        Assertions.assertEquals(OpenMode.SAME_WINDOW, instance.getOpenInNewWindow());
    }

    @Test
    public void testGetOpenInNewWindowReturnsUserPreference() throws IOException {
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        COSDictionary dictionary = new COSDictionary();
        instance.setCOSObject(dictionary); // Assuming a method to set the COSObject exists
        Assertions.assertEquals(OpenMode.USER_PREFERENCE, instance.getOpenInNewWindow());
    }
}