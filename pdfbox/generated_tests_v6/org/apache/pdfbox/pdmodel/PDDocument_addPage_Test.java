package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocument_addPage_Test {

    @Test
    public void addPage_happyPath() throws IOException {
        PDDocument document = new PDDocument();
        PDPage page = new PDPage();
        document.addPage(page);
        Assertions.assertEquals(1, document.getPages().getCount(), "The page count should be 1 after adding a page.");
    }

    @Test
    public void addPage_nullPage() throws Exception {
        PDDocument document = new PDDocument();
        Assertions.assertThrows(NullPointerException.class, () -> document.addPage(null));
    }

    @Test
    public void addPage_multiplePages() throws IOException {
        PDDocument document = new PDDocument();
        PDPage page1 = new PDPage();
        PDPage page2 = new PDPage();
        document.addPage(page1);
        document.addPage(page2);
        Assertions.assertEquals(2, document.getPages().getCount(), "The page count should be 2 after adding two pages.");
    }
}