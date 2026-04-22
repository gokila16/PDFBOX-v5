package org.apache.pdfbox.pdmodel.interactive.action;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDActionLaunch_setOpenInNewWindow_Test {

    @Test
    public void testSetOpenInNewWindowWithUserPreference() throws IOException {
        PDActionLaunch instance = new PDActionLaunch();
        OpenMode value = OpenMode.values()[0]; // USER_PREFERENCE
        instance.setOpenInNewWindow(value);
        Assertions.assertFalse(instance.getCOSObject().containsKey(COSName.NEW_WINDOW));
    }

    @Test
    public void testSetOpenInNewWindowWithSameWindow() throws IOException {
        PDActionLaunch instance = new PDActionLaunch();
        OpenMode value = OpenMode.values()[1]; // SAME_WINDOW
        instance.setOpenInNewWindow(value);
        Assertions.assertEquals(COSBoolean.FALSE, instance.getCOSObject().getItem(COSName.NEW_WINDOW));
    }

    @Test
    public void testSetOpenInNewWindowWithNewWindow() throws IOException {
        PDActionLaunch instance = new PDActionLaunch();
        OpenMode value = OpenMode.values()[2]; // NEW_WINDOW
        instance.setOpenInNewWindow(value);
        Assertions.assertEquals(COSBoolean.TRUE, instance.getCOSObject().getItem(COSName.NEW_WINDOW));
    }

    @Test
    public void testSetOpenInNewWindowWithNull() throws Exception {
        PDActionLaunch instance = new PDActionLaunch();
        instance.setOpenInNewWindow(null);
        Assertions.assertFalse(instance.getCOSObject().containsKey(COSName.NEW_WINDOW));
    }
}