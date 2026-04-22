package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType0Font_addToSubset_Test {

    @Test
    public void addToSubsetHappyPath() throws IOException {
        COSDictionary dict = new COSDictionary();
        PDType0Font instance = new PDType0Font(dict);
        instance.willBeSubset();
        Assertions.assertDoesNotThrow(() -> instance.addToSubset(65));
    }

    @Test
    public void addToSubsetThrowsIllegalStateException() throws IOException {
        COSDictionary dict = new COSDictionary();
        PDType0Font instance = new PDType0Font(dict);
        Assertions.assertThrows(IllegalStateException.class, () -> instance.addToSubset(65));
    }

    @Test
    public void addToSubsetEdgeCase() throws IOException {
        COSDictionary dict = new COSDictionary();
        PDType0Font instance = new PDType0Font(dict);
        instance.willBeSubset();
        Assertions.assertDoesNotThrow(() -> instance.addToSubset(0x10FFFF));
    }
}