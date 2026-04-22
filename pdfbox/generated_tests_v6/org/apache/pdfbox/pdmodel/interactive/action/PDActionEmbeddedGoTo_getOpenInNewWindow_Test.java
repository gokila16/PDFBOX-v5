package org.apache.pdfbox.pdmodel.interactive.action;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDActionEmbeddedGoTo_getOpenInNewWindow_Test {

    @Test
    public void testGetOpenInNewWindowReturnsNewWindow() throws IOException {
        COSBoolean cosBoolean = new COSBoolean(true);
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.NEW_WINDOW, cosBoolean);
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        instance.setCOSObject(cosDictionary);
        Assertions.assertEquals(PDActionEmbeddedGoTo.OpenMode.NEW_WINDOW, instance.getOpenInNewWindow());
    }

    @Test
    public void testGetOpenInNewWindowReturnsSameWindow() throws IOException {
        COSBoolean cosBoolean = new COSBoolean(false);
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.NEW_WINDOW, cosBoolean);
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        instance.setCOSObject(cosDictionary);
        Assertions.assertEquals(PDActionEmbeddedGoTo.OpenMode.SAME_WINDOW, instance.getOpenInNewWindow());
    }

    @Test
    public void testGetOpenInNewWindowReturnsUserPreference() throws IOException {
        COSDictionary cosDictionary = new COSDictionary();
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        instance.setCOSObject(cosDictionary);
        Assertions.assertEquals(PDActionEmbeddedGoTo.OpenMode.USER_PREFERENCE, instance.getOpenInNewWindow());
    }
}