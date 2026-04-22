package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSStream;

public class PDAppearanceEntry_getAppearanceStream_Test {

    @Test
    public void getAppearanceStreamThrowsIllegalStateExceptionWhenNotStream() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDAppearanceEntry instance = new PDAppearanceEntry(dictionary);

        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.getAppearanceStream());
    }

    @Test
    public void getAppearanceStreamReturnsStreamWhenIsStream() throws Exception {
        // Setup:
        COSStream stream = new COSStream();
        PDAppearanceEntry instance = new PDAppearanceEntry(stream);

        // Method calls:
        PDAppearanceStream result = instance.getAppearanceStream();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDAppearanceStream.class, result);
    }
}