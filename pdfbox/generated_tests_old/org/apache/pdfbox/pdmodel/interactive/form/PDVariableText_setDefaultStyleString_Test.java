package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDVariableText_setDefaultStyleString_Test {

    private PDVariableText pdVariableText;

    // A simple subclass to allow instantiation of the abstract class
    private static class TestPDVariableText extends PDVariableText {
        @Override
        protected void constructAppearances() {
            // Minimal implementation to satisfy the abstract method requirement
        }
    }

    @BeforeEach
    void setUp() {
        pdVariableText = new TestPDVariableText();
    }

    @Test
    void testSetDefaultStyleString_WithValidString_ShouldSetDefaultStyle() {
        // Arrange
        String expectedStyleString = "Bold";

        // Act
        pdVariableText.setDefaultStyleString(expectedStyleString);

        // Assert
        COSString actualStyleString = (COSString) pdVariableText.getCOSObject().getItem(COSName.DS);
        assertEquals(expectedStyleString, actualStyleString.getString());
    }

    @Test
    void testSetDefaultStyleString_WithNull_ShouldRemoveDefaultStyle() {
        // Arrange
        pdVariableText.setDefaultStyleString("Italic"); // Set an initial style

        // Act
        pdVariableText.setDefaultStyleString(null);

        // Assert
        COSString actualStyleString = (COSString) pdVariableText.getCOSObject().getItem(COSName.DS);
        assertNull(actualStyleString, "The default style string should be removed.");
    }
}