package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType0Font_subset_Test {

    @Test
    public void subsetHappyPath() throws IOException {
        PDType0Font instance = new PDType0Font((COSDictionary) null);
        Assertions.assertDoesNotThrow(() -> instance.subset());
    }

    @Test
    public void subsetThrowsIllegalStateException() throws IOException {
        PDType0Font instance = new PDType0Font((COSDictionary) null);
        Assertions.assertThrows(IllegalStateException.class, () -> instance.subset());
    }

    @Test
    public void subsetClosesTtf() throws IOException {
        PDType0Font instance = new PDType0Font((COSDictionary) null);
        instance.subset();
        Assertions.assertNull(instance.getTtf());
    }
}