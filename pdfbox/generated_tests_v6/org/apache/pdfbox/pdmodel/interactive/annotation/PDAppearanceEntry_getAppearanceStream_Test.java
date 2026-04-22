package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAppearanceEntry_getAppearanceStream_Test {

    @Test
    public void happyPathGetAppearanceStream() throws Exception {
        PDAppearanceEntry instance = new PDAppearanceEntry((COSDictionary) null);
        COSStream entryStream = (COSStream) instance.getAppearanceStream(); // Corrected line
        Assertions.assertNotNull(entryStream);
    }

    @Test
    public void illegalStateExceptionWhenNotStream() throws Exception {
        PDAppearanceEntry instance = new PDAppearanceEntry((COSDictionary) null);
        // TODO: Set up the instance to ensure it is not a stream
        Assertions.assertThrows(IllegalStateException.class, () -> instance.getAppearanceStream());
    }

    @Test
    public void nullEntryThrowsNullPointerException() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> new PDAppearanceEntry(null));
    }
}