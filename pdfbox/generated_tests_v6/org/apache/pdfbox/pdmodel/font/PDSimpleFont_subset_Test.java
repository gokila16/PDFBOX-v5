package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.PDSimpleFont;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSimpleFont_subset_Test {

    @Test
    public void subsetHappyPath() throws IOException {
        PDSimpleFont instance = PDType1Font.getStandardFont("Helvetica");
        Assertions.assertDoesNotThrow(() -> instance.subset());
    }

    @Test
    public void subsetUnsupportedOperation() throws Exception {
        PDSimpleFont instance = PDType1Font.getStandardFont("Helvetica");
        Assertions.assertThrows(UnsupportedOperationException.class, () -> instance.subset());
    }

    @Test
    public void subsetIOException() throws IOException {
        PDSimpleFont instance = PDType1Font.getStandardFont("Helvetica"); // TODO: Setup to simulate IOException
        Assertions.assertThrows(IOException.class, () -> instance.subset());
    }
}