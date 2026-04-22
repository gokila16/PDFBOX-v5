package org.apache.pdfbox.multipdf;

import java.io.IOException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.multipdf.PDFCloneUtility;
import org.apache.pdfbox.pdmodel.PDDocument; // Added import for PDDocument

public class PDFCloneUtility_cloneForNewDocument_Test
{
    @Test
    void cloneForNewDocument_nullBase_returnsNull() throws IOException
    {
        // Setup
        PDDocument document = new PDDocument(); // Create a PDDocument instance
        PDFCloneUtility cloneUtility = new PDFCloneUtility(document); // Pass it to the constructor
        COSBase base = null;

        // Method calls
        COSBase result = cloneUtility.cloneForNewDocument((COSBase) base);

        // Assertions
        assertNull(result);
        document.close(); // Close the document
    }

    @Test
    void cloneForNewDocument_baseAlreadyCloned_returnsExistingClone() throws IOException
    {
        // Setup
        PDDocument document = new PDDocument(); // Create a PDDocument instance
        PDFCloneUtility cloneUtility = new PDFCloneUtility(document); // Pass it to the constructor
        COSArray originalBase = new COSArray();
        // First call to populate internal maps with originalBase and its clone
        COSBase firstClone = cloneUtility.cloneForNewDocument(originalBase);

        // Method calls
        COSBase secondClone = cloneUtility.cloneForNewDocument(originalBase);

        // Assertions
        assertNotNull(firstClone);
        assertNotNull(secondClone);
        assertSame(firstClone, secondClone);
        assertNotSame(originalBase, secondClone);
        document.close(); // Close the document
    }

    @Test
    void cloneForNewDocument_baseIsAClone_returnsBaseItself() throws IOException
    {
        // Setup
        PDDocument document = new PDDocument(); // Create a PDDocument instance
        PDFCloneUtility cloneUtility = new PDFCloneUtility(document); // Pass it to the constructor
        COSDictionary originalBase = new COSDictionary();
        // First call to create a clone and add it to cloneUtility.clonedValues
        COSBase firstClone = cloneUtility.cloneForNewDocument(originalBase);
        // The 'firstClone' object is now in cloneUtility.clonedValues

        // Method calls
        COSBase result = cloneUtility.cloneForNewDocument(firstClone);

        // Assertions
        assertNotNull(firstClone);
        assertNotNull(result);
        assertSame(firstClone, result);
        document.close(); // Close the document
    }

    @Test
    void cloneForNewDocument_newBase_createsAndReturnsNewClone() throws IOException
    {
        // Setup
        PDDocument document = new PDDocument(); // Create a PDDocument instance
        PDFCloneUtility cloneUtility = new PDFCloneUtility(document); // Pass it to the constructor
        COSArray originalBase = new COSArray();

        // Method calls
        COSBase result = cloneUtility.cloneForNewDocument(originalBase);

        // Assertions
        assertNotNull(result);
        assertNotSame(originalBase, result);
        assertTrue(result instanceof COSArray);
        document.close(); // Close the document
    }
}