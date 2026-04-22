package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.filespecification.PDFileSpecification;
import java.io.IOException;
import java.net.URISyntaxException;

import static org.junit.jupiter.api.Assertions.*;

public class PDActionLaunch_setOpenInNewWindow_Test
{
    @Test
    void setOpenInNewWindow_nullValue_removesItem() throws Exception
    {
        // Setup:
        PDActionLaunch instance = new PDActionLaunch();
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setBoolean(COSName.NEW_WINDOW, true); // Pre-populate to ensure removeItem has an effect

        // Method calls:
        instance.setOpenInNewWindow(null);

        // Assertions:
        assertFalse(instance.getCOSObject().containsKey(COSName.NEW_WINDOW));
    }

    @Test
    void setOpenInNewWindow_userPreference_removesItem() throws Exception
    {
        // Setup:
        PDActionLaunch instance = new PDActionLaunch();
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setBoolean(COSName.NEW_WINDOW, true); // Pre-populate to ensure removeItem has an effect
        PDActionLaunch.OpenMode value = PDActionLaunch.OpenMode.USER_PREFERENCE;

        // Method calls:
        instance.setOpenInNewWindow(value);

        // Assertions:
        assertFalse(instance.getCOSObject().containsKey(COSName.NEW_WINDOW));
    }

    @Test
    void setOpenInNewWindow_sameWindow_setsFalse() throws Exception
    {
        // Setup:
        PDActionLaunch instance = new PDActionLaunch();
        PDActionLaunch.OpenMode value = PDActionLaunch.OpenMode.SAME_WINDOW;

        // Method calls:
        instance.setOpenInNewWindow(value);

        // Assertions:
        assertTrue(instance.getCOSObject().containsKey(COSName.NEW_WINDOW));
        assertEquals(COSBoolean.FALSE, instance.getCOSObject().getItem(COSName.NEW_WINDOW));
        assertFalse(instance.getCOSObject().getBoolean(COSName.NEW_WINDOW, true));
    }

    @Test
    void setOpenInNewWindow_newWindow_setsTrue() throws Exception
    {
        // Setup:
        PDActionLaunch instance = new PDActionLaunch();
        PDActionLaunch.OpenMode value = PDActionLaunch.OpenMode.NEW_WINDOW;

        // Method calls:
        instance.setOpenInNewWindow(value);

        // Assertions:
        assertTrue(instance.getCOSObject().containsKey(COSName.NEW_WINDOW));
        assertEquals(COSBoolean.TRUE, instance.getCOSObject().getItem(COSName.NEW_WINDOW));
        assertTrue(instance.getCOSObject().getBoolean(COSName.NEW_WINDOW, false));
    }
}