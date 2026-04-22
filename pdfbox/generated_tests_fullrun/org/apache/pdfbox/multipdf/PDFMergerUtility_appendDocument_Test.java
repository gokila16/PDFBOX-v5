package org.apache.pdfbox.multipdf;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.net.URISyntaxException;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDFMergerUtility_appendDocument_Test {

    @Test
    public void appendDocument_sourceClosed_throwsIOException() throws URISyntaxException, IOException {
        PDFMergerUtility merger = new PDFMergerUtility();
        PDDocument destination = new PDDocument();
        PDDocument source = new PDDocument();
        source.close();
        assertThrows(IOException.class, () -> merger.appendDocument(destination, source));
        destination.close();
    }

    @Test
    public void appendDocument_destinationClosed_throwsIOException() throws URISyntaxException, IOException {
        PDFMergerUtility merger = new PDFMergerUtility();
        PDDocument destination = new PDDocument();
        destination.close();
        PDDocument source = new PDDocument();
        assertThrows(IOException.class, () -> merger.appendDocument(destination, source));
        source.close();
    }

    @Test
    public void appendDocument_sourceHasHigherVersion_updatesDestinationVersion() throws URISyntaxException, IOException {
        PDFMergerUtility merger = new PDFMergerUtility();
        PDDocument destination = new PDDocument();
        destination.setVersion(1.4f);
        PDDocument source = new PDDocument();
        source.setVersion(1.7f);
        merger.appendDocument(destination, source);
        assertEquals(1.7f, destination.getVersion(), 0.001f);
        destination.close();
        source.close();
    }
}