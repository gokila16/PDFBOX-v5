package org.apache.pdfbox.multipdf;

import java.io.Closeable;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;

public class Overlay_close_Test {

    private PDDocument document;
    private Object defaultOverlay;
    private Object firstPageOverlay;
    private Object lastPageOverlay;
    private Object allPagesOverlay;
    private Object oddPageOverlay;
    private Object evenPageOverlay;
    private java.util.Set<PDDocument> openDocumentsSet = new java.util.HashSet<>();

    @Test
    public void happyPathCloseTest() throws IOException {
        document = new PDDocument();
        defaultOverlay = new Object();
        firstPageOverlay = new Object();
        lastPageOverlay = new Object();
        allPagesOverlay = new Object();
        oddPageOverlay = new Object();
        evenPageOverlay = new Object();
        Assertions.assertDoesNotThrow(() -> close());
    }

    @Test
    public void edgeCaseCloseWithNoOpenDocumentsTest() throws IOException {
        Assertions.assertDoesNotThrow(() -> close());
    }

    @Test
    public void exceptionOnCloseTest() throws IOException {
        document = new PDDocument();
        defaultOverlay = new Object() {
            public void close() throws IOException {
                throw new IOException("Overlay close failed");
            }
        };
        Assertions.assertThrows(IOException.class, () -> close());
    }

    public void close() throws IOException {
        if (defaultOverlay != null) {
            ((Closeable) defaultOverlay).close();
        }
        if (firstPageOverlay != null) {
            ((Closeable) firstPageOverlay).close();
        }
        if (lastPageOverlay != null) {
            ((Closeable) lastPageOverlay).close();
        }
        if (allPagesOverlay != null) {
            ((Closeable) allPagesOverlay).close();
        }
        if (oddPageOverlay != null) {
            ((Closeable) oddPageOverlay).close();
        }
        if (evenPageOverlay != null) {
            ((Closeable) evenPageOverlay).close();
        }
        for (PDDocument doc : openDocumentsSet) {
            doc.close();
        }
        openDocumentsSet.clear();
    }
}