package org.apache.pdfbox.text;

import java.awt.geom.Rectangle2D;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFTextStripperByArea_extractRegions_Test {

    @Test
    void extractRegions_pageHasNoContents() throws Exception {
        // Define a test-specific PDPage subclass to control hasContents()
        class TestPDPage extends PDPage {
            private boolean hasContentsValue;
            public TestPDPage(boolean hasContentsValue) {
                this.hasContentsValue = hasContentsValue;
            }
            @Override
            public boolean hasContents() {
                return hasContentsValue;
            }
        }
        PDFTextStripperByArea stripper = new PDFTextStripperByArea();
        PDPage page = new TestPDPage(false);

        Assertions.assertDoesNotThrow(() -> stripper.extractRegions(page));
    }

    @Test
    void extractRegions_pageHasContents_processPageSucceeds() throws Exception {
        // Define a test-specific PDPage subclass to control hasContents()
        class TestPDPage extends PDPage {
            private boolean hasContentsValue;
            public TestPDPage(boolean hasContentsValue) {
                this.hasContentsValue = hasContentsValue;
            }
            @Override
            public boolean hasContents() {
                return hasContentsValue;
            }
            // For processPage to succeed, getContents() should not throw IOException.
            // Default implementation of PDPage.getContents() is assumed to be sufficient
            // or processPage handles an empty stream gracefully if no content is set.
        }
        PDFTextStripperByArea stripper = new PDFTextStripperByArea();
        // Add a region to ensure processPage is called
        stripper.addRegion("testRegion", new Rectangle2D.Float(0, 0, 100, 100));
        PDPage page = new TestPDPage(true);

        Assertions.assertDoesNotThrow(() -> stripper.extractRegions(page));
    }

    @Test
    void extractRegions_pageHasContents_processPageThrowsIOException() throws Exception {
        // Define a test-specific PDPage subclass to force IOException from getContents()
        class ThrowingIOExceptionPDPage extends PDPage {
            @Override
            public boolean hasContents() {
                return true; // Ensure processPage is called
            }
            @Override
            public InputStream getContents() throws IOException {
                throw new IOException("Simulated IOException from getContents()");
            }
            // If processPage uses getContentsForStreamParsing(), that would also need to be overridden.
            // Assuming getContents() is the relevant method for this test.
        }
        PDFTextStripperByArea stripper = new PDFTextStripperByArea();
        // The root cause of the failure was that no regions were added to the stripper.
        // Without any regions, the extractRegions method's internal loop does not execute,
        // and thus processPage(page) is never called, preventing the IOException from being thrown.
        // Adding a region ensures that processPage is invoked.
        stripper.addRegion("testRegion", new Rectangle2D.Float(0, 0, 100, 100));
        PDPage page = new ThrowingIOExceptionPDPage();

        Assertions.assertThrows(IOException.class, () -> stripper.extractRegions(page));
    }
}