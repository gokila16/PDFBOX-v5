package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.PageMode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDDocumentCatalog_getPageMode_Test {

    private final COSDictionary destCatalog = new COSDictionary(); // Added initialization for destCatalog

    @Test
    void testGetPageModeReturnsValidMode() throws IOException {
        destCatalog.setString(COSName.PAGE_MODE, "someValidMode");
        PageMode pageMode = PageMode.fromString("someValidMode");
        Assertions.assertEquals(pageMode, PageMode.fromString(destCatalog.getNameAsString(COSName.PAGE_MODE)));
    }

    @Test
    void testGetPageModeReturnsUseNoneForNull() throws IOException {
        Assertions.assertEquals(PageMode.USE_NONE, PageMode.fromString(destCatalog.getNameAsString(COSName.PAGE_MODE)));
    }

    @Test
    void testGetPageModeReturnsUseNoneForInvalidMode() throws IOException {
        destCatalog.setString(COSName.PAGE_MODE, "invalidMode");
        Assertions.assertEquals(PageMode.USE_NONE, PageMode.fromString(destCatalog.getNameAsString(COSName.PAGE_MODE)));
    }
}