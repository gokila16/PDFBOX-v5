package org.apache.pdfbox.contentstream;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Test;

public class PDFStreamEngine_processPage_Test {

    @Test
    public void processPageWithContents() throws IOException {
        PDFTextStripper instance = new PDFTextStripper();
        PDPage page = new PDPage() {
            @Override
            public boolean hasContents() {
                return true;
            }
        };
        instance.processPage(page);
        // In a real test environment, you would verify that processStream is called
    }

    @Test
    public void processPageWithoutContents() throws IOException {
        PDFTextStripper instance = new PDFTextStripper();
        PDPage page = new PDPage() {
            @Override
            public boolean hasContents() {
                return false;
            }
        };
        instance.processPage(page);
        // In a real test environment, you would verify that processStream is not called
    }
}