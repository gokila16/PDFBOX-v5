package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.lang.UnsupportedOperationException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.font.PDSimpleFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.cos.COSDictionary; // Added import for COSDictionary

public class PDSimpleFont_subset_Test
{
    @Test
    void subsetThrowsUnsupportedOperationException() throws Exception
    {
        // Setup: PDSimpleFont instance = PDType1Font.HELVETICA;
        // The variable HELVETICA does not exist on PDType1Font.
        // We need to instantiate a concrete PDSimpleFont that uses the default subset() implementation.
        // PDType1Font is a subclass of PDSimpleFont and does not override subset().
        // We can use its protected constructor with a COSDictionary, as COSDictionary is allowed and the test is in the same package.
        PDSimpleFont instance = new PDType1Font(new COSDictionary());

        // Assertions: Assertions.assertThrows(UnsupportedOperationException.class, () -> instance.subset());
        Assertions.assertThrows(UnsupportedOperationException.class, () -> instance.subset());
    }
}