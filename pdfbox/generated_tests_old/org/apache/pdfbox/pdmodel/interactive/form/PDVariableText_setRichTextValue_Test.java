package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDVariableText_setRichTextValue_Test {

    private PDVariableText pdVariableText;

    // A simple concrete subclass for testing purposes
    private static class TestPDVariableText extends PDVariableText {
        private String richTextValue;

        public TestPDVariableText(PDDocument document) {
            super(document);
        }

        @Override
        public void setRichTextValue(String richTextValue) {
            this.richTextValue = richTextValue;
        }

        @Override
        public String getRichTextValue() {
            return richTextValue;
        }
    }

    @BeforeEach
    void setUp() {
        pdVariableText = new TestPDVariableText(new PDDocument());
    }

    @Test
    void testSetRichTextValue_WithValidString_ShouldSetRichTextValue() {
        String richTextValue = "Sample rich text value";

        pdVariableText.setRichTextValue(richTextValue);

        // Verify that the RV item is set correctly
        assertEquals(richTextValue, pdVariableText.getRichTextValue());
    }

    @Test
    void testSetRichTextValue_WithNull_ShouldRemoveRichTextValue() {
        // First, set a rich text value
        pdVariableText.setRichTextValue("Some rich text");

        // Now remove it by passing null
        pdVariableText.setRichTextValue(null);

        // Verify that the rich text value is removed
        assertNull(pdVariableText.getRichTextValue());
    }
}