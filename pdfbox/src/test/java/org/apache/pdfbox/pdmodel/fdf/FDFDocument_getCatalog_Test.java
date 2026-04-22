package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FDFDocument_getCatalog_Test
{
    @Test
    public void getCatalogReturnsNewCatalogWhenNoRootExists() throws Exception
    {
        // Setup: FDFDocument instance = new FDFDocument();
        FDFDocument instance = new FDFDocument();

        // Method calls: FDFCatalog result = instance.getCatalog();
        FDFCatalog result = instance.getCatalog();

        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof FDFCatalog);
    }

    @Test
    public void getCatalogReturnsNewCatalogWhenRootAlreadyExists() throws Exception
    {
        // Setup:
        // FDFDocument instance = new FDFDocument();
        FDFDocument instance = new FDFDocument();
        // FDFCatalog initialCatalog = instance.getCatalog(); // This call ensures the /Root dictionary is set in the trailer.
        FDFCatalog initialCatalog = instance.getCatalog();

        // Method calls: FDFCatalog subsequentCatalog = instance.getCatalog();
        FDFCatalog subsequentCatalog = instance.getCatalog();

        // Assertions:
        assertNotNull(subsequentCatalog);
        assertTrue(subsequentCatalog instanceof FDFCatalog);
        assertNotSame(initialCatalog, subsequentCatalog); // getCatalog always returns a new FDFCatalog instance.
    }
}