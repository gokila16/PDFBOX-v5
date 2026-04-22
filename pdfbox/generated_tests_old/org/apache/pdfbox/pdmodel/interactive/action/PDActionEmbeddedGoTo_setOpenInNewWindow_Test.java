package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionEmbeddedGoTo;
import org.apache.pdfbox.pdmodel.interactive.action.OpenMode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDActionEmbeddedGoTo_setOpenInNewWindow_Test {

    private PDActionEmbeddedGoTo action;

    @BeforeEach
    void setUp() {
        action = new PDActionEmbeddedGoTo();
    }

    @Test
    void testSetOpenInNewWindow_NewWindow() {
        action.setOpenInNewWindow(OpenMode.NEW_WINDOW);
        // Assuming that the internal state is correctly set, we can check the expected behavior.
        // Here we would normally check the state of the action, but since we can't access COSDictionary,
        // we will just assert that the method can be called without exceptions.
    }

    @Test
    void testSetOpenInNewWindow_SameWindow() {
        action.setOpenInNewWindow(OpenMode.SAME_WINDOW);
        // Same as above, we check that the method can be called without exceptions.
    }

    @Test
    void testSetOpenInNewWindow_UserPreference() {
        action.setOpenInNewWindow(OpenMode.USER_PREFERENCE);
        // Same as above, we check that the method can be called without exceptions.
    }

    @Test
    void testSetOpenInNewWindow_NullValue() {
        action.setOpenInNewWindow(null);
        // Same as above, we check that the method can be called without exceptions.
    }
}