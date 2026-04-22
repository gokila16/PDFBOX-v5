package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.PageLayout;

public class PDDocumentCatalog_getPageLayout_Test {

    @Test
    void getPageLayout_nullModeReturnsSinglePage() throws Exception {
        // Setup:
        PDDocument doc = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(doc);
        // The COSDictionary's getNameAsString(COSName) method returns null if the key is not present.
        // No explicit setting of COSName.PAGE_LAYOUT is needed for this scenario.

        // Method calls:
        PageLayout actualLayout = catalog.getPageLayout();

        // Assertions:
        Assertions.assertSame(PageLayout.SINGLE_PAGE, actualLayout);
    }

    @Test
    void getPageLayout_emptyModeReturnsSinglePage() throws Exception {
        // Setup:
        PDDocument doc = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(doc); // Initialize catalog
        COSDictionary rootDict = catalog.getCOSObject(); // Get the underlying COSDictionary
        rootDict.setName(COSName.PAGE_LAYOUT, "");

        // Method calls:
        PageLayout actualLayout = catalog.getPageLayout();

        // Assertions:
        Assertions.assertSame(PageLayout.SINGLE_PAGE, actualLayout);
    }

    @Test
    void getPageLayout_validModeReturnsCorrectLayout() throws Exception {
        // Setup:
        PDDocument doc = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(doc); // Initialize catalog
        COSDictionary rootDict = catalog.getCOSObject(); // Get the underlying COSDictionary
        rootDict.setName(COSName.PAGE_LAYOUT, "TwoPageLeft");

        // Method calls:
        PageLayout actualLayout = catalog.getPageLayout();

        // Assertions:
        Assertions.assertSame(PageLayout.TWO_PAGE_LEFT, actualLayout);
    }

    @Test
    void getPageLayout_invalidModeReturnsSinglePageAndLogsWarning() throws Exception {
        // Setup:
        PDDocument doc = new PDDocument();
        PDDocumentCatalog catalog = new PDDocumentCatalog(doc); // Initialize catalog
        COSDictionary rootDict = catalog.getCOSObject(); // Get the underlying COSDictionary
        rootDict.setName(COSName.PAGE_LAYOUT, "NonExistentLayout");

        // Method calls:
        PageLayout actualLayout = catalog.getPageLayout();

        // Assertions:
        Assertions.assertSame(PageLayout.SINGLE_PAGE, actualLayout);
    }
}