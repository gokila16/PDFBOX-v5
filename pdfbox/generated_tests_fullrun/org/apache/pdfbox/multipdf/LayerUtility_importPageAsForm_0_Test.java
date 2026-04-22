package org.apache.pdfbox.multipdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows; // Corrected import for assertThrows
import org.junit.jupiter.api.function.Executable;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage; // Added import for PDPage

// Class name MUST be exactly: LayerUtility_importPageAsForm_0_Test
public class LayerUtility_importPageAsForm_0_Test { // Renamed class as per constraint 1

    @Test
    void throwsIndexOutOfBoundsExceptionForNegativePageNumber() {
        try (PDDocument targetDoc = new PDDocument(); // Document where the form will be imported
             PDDocument sourceDoc = new PDDocument()) { // Document from which the page will be imported
            
            // Add a page to the source document so that a valid page number (e.g., 0) would exist.
            // This ensures the IndexOutOfBoundsException is due to the negative page number, not an empty source document.
            sourceDoc.addPage(new PDPage()); 

            LayerUtility layerUtility = new LayerUtility(targetDoc); // Corrected constructor call: LayerUtility requires a PDDocument
            int invalidPageNumber = -1;
            Executable executable = () -> layerUtility.importPageAsForm(sourceDoc, invalidPageNumber);
            assertThrows(IndexOutOfBoundsException.class, executable, "Should throw IndexOutOfBoundsException for negative page number.");
        } catch (IOException e) {
            // In a test, rethrowing as a RuntimeException or failing the test is common.
            throw new RuntimeException("Test failed due to IOException: " + e.getMessage(), e);
        }
    }

    @Test
    void throwsIndexOutOfBoundsExceptionForPageNumberInEmptyDocument() {
        try (PDDocument targetDoc = new PDDocument(); // Document where the form will be imported
             PDDocument sourceDoc = new PDDocument()) { // Source document is intentionally empty
            
            LayerUtility layerUtility = new LayerUtility(targetDoc); // Corrected constructor call: LayerUtility requires a PDDocument
            int invalidPageNumber = 0; // Page 0 in an empty document
            Executable executable = () -> layerUtility.importPageAsForm(sourceDoc, invalidPageNumber);
            assertThrows(IndexOutOfBoundsException.class, executable, "Should throw IndexOutOfBoundsException for page number in an empty document.");
        } catch (IOException e) {
            // In a test, rethrowing as a RuntimeException or failing the test is common.
            throw new RuntimeException("Test failed due to IOException: " + e.getMessage(), e);
        }
    }
}