package org.apache.pdfbox.pdmodel.interactive.action;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class PDActionJavaScript_getAction_Test {

    private PDActionJavaScript action;

    @BeforeEach
    void setUp() {
        action = Mockito.mock(PDActionJavaScript.class);
    }

    @Test
    void testGetActionReturnsJavaScriptFromCOSString() {
        // Arrange
        String expectedJavaScript = "console.log('Hello, World!');";
        COSString cosString = new COSString(expectedJavaScript);
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(COSName.getPDFName("S"), cosString); // Assuming "S" is the key for the JavaScript

        Mockito.when(action.getCOSObject()).thenReturn(cosDictionary); // Return a COSDictionary

        // Act
        String actualJavaScript = action.getAction();

        // Assert
        assertEquals(expectedJavaScript, actualJavaScript, "The JavaScript returned should match the COSString value.");
    }

    @Test
    void testGetActionReturnsNullForUnsupportedType() {
        // Arrange
        Mockito.when(action.getCOSObject()).thenReturn(new COSDictionary()); // Return an empty COSDictionary

        // Act
        String actualJavaScript = action.getAction();

        // Assert
        assertNull(actualJavaScript, "The JavaScript returned should be null for unsupported types.");
    }
}