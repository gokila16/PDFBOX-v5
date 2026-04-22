package org.apache.pdfbox.pdmodel.interactive.action;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDActionRemoteGoTo_getOpenInNewWindow_Test {

    private PDActionRemoteGoTo actionRemoteGoTo;

    @BeforeEach
    void setUp() {
        actionRemoteGoTo = mock(PDActionRemoteGoTo.class);
    }

    @Test
    void testGetOpenInNewWindow_WhenNewWindowIsTrue_ShouldReturnNewWindow() {
        // Arrange
        when(actionRemoteGoTo.getCOSObject().getDictionaryObject(COSName.NEW_WINDOW)).thenReturn(COSBoolean.TRUE);

        // Act
        OpenMode result = actionRemoteGoTo.getOpenInNewWindow();

        // Assert
        assertEquals(OpenMode.NEW_WINDOW, result, "Expected to open in a new window.");
    }

    @Test
    void testGetOpenInNewWindow_WhenNewWindowIsFalse_ShouldReturnSameWindow() {
        // Arrange
        when(actionRemoteGoTo.getCOSObject().getDictionaryObject(COSName.NEW_WINDOW)).thenReturn(COSBoolean.FALSE);

        // Act
        OpenMode result = actionRemoteGoTo.getOpenInNewWindow();

        // Assert
        assertEquals(OpenMode.SAME_WINDOW, result, "Expected to open in the same window.");
    }

    @Test
    void testGetOpenInNewWindow_WhenNewWindowIsNotSet_ShouldReturnUserPreference() {
        // Arrange
        when(actionRemoteGoTo.getCOSObject().getDictionaryObject(COSName.NEW_WINDOW)).thenReturn(null);

        // Act
        OpenMode result = actionRemoteGoTo.getOpenInNewWindow();

        // Assert
        assertEquals(OpenMode.USER_PREFERENCE, result, "Expected to return user preference when NEW_WINDOW is not set.");
    }
}