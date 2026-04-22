package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class PDActionLaunch_setOpenInNewWindow_Test {

    private PDActionLaunch pdActionLaunch;
    private COSDictionary mockCOSDictionary;

    @BeforeEach
    void setUp() {
        mockCOSDictionary = new COSDictionary();
        pdActionLaunch = new PDActionLaunch(mockCOSDictionary);
    }

    @Test
    void testSetOpenInNewWindowWithNullValue() {
        pdActionLaunch.setOpenInNewWindow(null);
        assertFalse(mockCOSDictionary.containsKey(COSName.NEW_WINDOW), "Expected NEW_WINDOW to be removed when value is null");
    }

    @Test
    void testSetOpenInNewWindowWithUserPreference() {
        pdActionLaunch.setOpenInNewWindow(OpenMode.USER_PREFERENCE);
        assertFalse(mockCOSDictionary.getBoolean(COSName.NEW_WINDOW, false), "Expected NEW_WINDOW to be false when set to USER_PREFERENCE");
    }

    @Test
    void testSetOpenInNewWindowWithSameWindow() {
        pdActionLaunch.setOpenInNewWindow(OpenMode.SAME_WINDOW);
        assertFalse(mockCOSDictionary.getBoolean(COSName.NEW_WINDOW, false), "Expected NEW_WINDOW to be false when set to SAME_WINDOW");
    }

    @Test
    void testSetOpenInNewWindowWithNewWindow() {
        pdActionLaunch.setOpenInNewWindow(OpenMode.NEW_WINDOW);
        assertTrue(mockCOSDictionary.getBoolean(COSName.NEW_WINDOW, false), "Expected NEW_WINDOW to be true when set to NEW_WINDOW");
    }
}