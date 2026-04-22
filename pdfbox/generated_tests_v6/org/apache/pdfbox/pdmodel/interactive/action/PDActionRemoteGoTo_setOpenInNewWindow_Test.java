package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDActionRemoteGoTo_setOpenInNewWindow_Test {

    @Test
    public void testSetOpenInNewWindowWithUserPreference() throws Exception {
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        OpenMode value = OpenMode.values()[0]; 
        instance.setOpenInNewWindow(value);
        Assertions.assertFalse(instance.getCOSObject().containsKey(COSName.NEW_WINDOW));
    }

    @Test
    public void testSetOpenInNewWindowWithSameWindow() throws Exception {
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        OpenMode value = OpenMode.SAME_WINDOW; 
        instance.setOpenInNewWindow(value);
        Assertions.assertEquals(COSBoolean.FALSE, instance.getCOSObject().getItem(COSName.NEW_WINDOW));
    }

    @Test
    public void testSetOpenInNewWindowWithNewWindow() throws Exception {
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        OpenMode value = OpenMode.NEW_WINDOW; 
        instance.setOpenInNewWindow(value);
        Assertions.assertEquals(COSBoolean.TRUE, instance.getCOSObject().getItem(COSName.NEW_WINDOW));
    }

    @Test
    public void testSetOpenInNewWindowWithNull() throws Exception {
        PDActionRemoteGoTo instance = new PDActionRemoteGoTo();
        instance.setOpenInNewWindow(null);
        Assertions.assertFalse(instance.getCOSObject().containsKey(COSName.NEW_WINDOW));
    }
}