package org.apache.pdfbox.pdfparser;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSObjectKey;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDFXrefStreamParser_parse_Test {

    @Test
    public void parseValidXrefTrailer() throws IOException {
        COSStream stream = (COSStream) null; // Create a variable for the stream
        PDFXrefStreamParser instance = new PDFXrefStreamParser(stream, (COSDocument) null);
        XrefTrailerResolver resolver = new XrefTrailerResolver();
        instance.parse(resolver);
        assertNotNull(resolver.getContainedObjectNumbers(0));
    }

    @Test
    public void parseWithEmptyStream() throws IOException {
        COSStream stream = (COSStream) null; // Create a variable for the stream
        PDFXrefStreamParser instance = new PDFXrefStreamParser(stream, (COSDocument) null);
        XrefTrailerResolver resolver = new XrefTrailerResolver();
        instance.parse(resolver);
        assertTrue(resolver.getContainedObjectNumbers(0).isEmpty());
    }

    @Test
    public void parseThrowsIOException() throws Exception {
        COSStream stream = (COSStream) null; // Create a variable for the stream
        PDFXrefStreamParser instance = new PDFXrefStreamParser(stream, (COSDocument) null);
        XrefTrailerResolver resolver = new XrefTrailerResolver();
        assertThrows(IOException.class, () -> instance.parse(resolver));
    }
}