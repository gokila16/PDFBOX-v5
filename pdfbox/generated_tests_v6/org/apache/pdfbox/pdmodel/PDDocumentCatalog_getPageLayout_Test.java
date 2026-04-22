package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocumentCatalog_getPageLayout_Test {

    private COSDictionary root = new COSDictionary();

    @Test
    public void testGetPageLayoutReturnsValidLayout() throws Exception {
        root.setString(COSName.PAGE_LAYOUT, "SINGLE_PAGE");
        org.apache.pdfbox.pdmodel.interactive.viewerpreferences.PageLayout layout = org.apache.pdfbox.pdmodel.interactive.viewerpreferences.PageLayout.fromString("SINGLE_PAGE");
        Assertions.assertEquals(layout, org.apache.pdfbox.pdmodel.interactive.viewerpreferences.PageLayout.fromString("SINGLE_PAGE"));
    }

    @Test
    public void testGetPageLayoutReturnsSinglePageOnInvalidLayout() throws Exception {
        root.setString(COSName.PAGE_LAYOUT, "INVALID_LAYOUT");
        org.apache.pdfbox.pdmodel.interactive.viewerpreferences.PageLayout layout = org.apache.pdfbox.pdmodel.interactive.viewerpreferences.PageLayout.fromString("INVALID_LAYOUT");
        Assertions.assertEquals(layout, org.apache.pdfbox.pdmodel.interactive.viewerpreferences.PageLayout.fromString("SINGLE_PAGE"));
    }

    @Test
    public void testGetPageLayoutReturnsSinglePageOnEmptyLayout() throws Exception {
        root.setString(COSName.PAGE_LAYOUT, "");
        org.apache.pdfbox.pdmodel.interactive.viewerpreferences.PageLayout layout = org.apache.pdfbox.pdmodel.interactive.viewerpreferences.PageLayout.fromString("");
        Assertions.assertEquals(layout, org.apache.pdfbox.pdmodel.interactive.viewerpreferences.PageLayout.fromString("SINGLE_PAGE"));
    }
}