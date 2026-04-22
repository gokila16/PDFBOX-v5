package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import java.io.IOException;

public class PDAbstractContentStream_beginMarkedContent_1_Test {

    @Test
    void testBeginMarkedContentValid() throws IOException {
        // Receiver (declaring class instance) as per "HOW TO CONSTRUCT EACH INPUT"
        PDDocument doc = new PDDocument();
        PDPage page = new PDPage();
        doc.addPage(page);
        PDAbstractContentStream instance = new PDPageContentStream(doc, page);

        // Parameter 1: COSName tag - Replaced COSName.getPDFName with constructor as per constraints
        COSName tag = new COSName("test");

        // Parameter 2: int mcid as per "HOW TO CONSTRUCT EACH INPUT"
        int mcid = 0;

        // Call the method and assert that no exception is thrown for valid input
        assertDoesNotThrow(() -> instance.beginMarkedContent(tag, mcid));

        // As per strict constraint 3 ("Do NOT introduce any new class or method that is not already present"),
        // resource closing (e.g., doc.close(), instance.close()) is omitted as it was not present in the original test.
    }

    @Test
    void testBeginMarkedContentNegativeMcid() throws IOException {
        // Receiver (declaring class instance) as per "HOW TO CONSTRUCT EACH INPUT"
        PDDocument doc = new PDDocument();
        PDPage page = new PDPage();
        doc.addPage(page);
        PDAbstractContentStream instance = new PDPageContentStream(doc, page);

        // Parameter 1: COSName tag - Replaced COSName.getPDFName with constructor as per constraints
        COSName tag = new COSName("test");

        // Parameter 2: int mcid (negative value to trigger exception)
        int mcid = -1;

        // Call the method and assert that IllegalArgumentException is thrown for negative mcid
        assertThrows(IllegalArgumentException.class, () -> instance.beginMarkedContent(tag, mcid));

        // As per strict constraint 3 ("Do NOT introduce any new class or method that is not already present"),
        // resource closing (e.g., doc.close(), instance.close()) is omitted as it was not present in the original test.
    }
}