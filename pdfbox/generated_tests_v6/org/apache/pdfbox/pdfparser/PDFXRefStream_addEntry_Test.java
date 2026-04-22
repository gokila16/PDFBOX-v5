package org.apache.pdfbox.pdfparser;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.pdfparser.xref.XReferenceEntry;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDFXRefStream_addEntry_Test {

    @Test
    public void addEntry_happyPath() throws IOException {
        PDFXRefStream instance = new PDFXRefStream((COSDocument) null);
        XReferenceEntry entry = new XReferenceEntry(); // Placeholder for actual entry construction
        instance.addEntry(entry);
        assertTrue(instance.streamData.contains(entry), "Entry should be added to streamData");
    }

    @Test
    public void addEntry_duplicateEntry() throws IOException {
        PDFXRefStream instance = new PDFXRefStream((COSDocument) null);
        XReferenceEntry entry = new XReferenceEntry(); // Placeholder for actual entry construction
        instance.addEntry(entry); // Add the entry first
        instance.addEntry(entry); // Attempt to add the same entry again
        assertEquals(1, instance.streamData.size(), "Duplicate entry should not increase streamData size");
    }

    @Test
    public void addEntry_nullEntry() throws Exception {
        PDFXRefStream instance = new PDFXRefStream((COSDocument) null);
        assertThrows(NullPointerException.class, () -> instance.addEntry(null), "Adding null entry should throw NullPointerException");
    }
}