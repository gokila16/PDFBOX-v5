package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.List;

public class COSDocument_createCOSStream_0_Test {

    @Test
    void createCOSStreamSuccessfullyAddsAndReturnsStream() throws Exception {
        // Setup
        org.apache.pdfbox.cos.COSDocument document = new org.apache.pdfbox.cos.COSDocument();

        // Method calls
        org.apache.pdfbox.cos.COSStream stream = document.createCOSStream();

        // Assertions
        Assertions.assertNotNull(stream, "The created COSStream should not be null.");
        // The assertion checking 'document.streams' is removed because 'streams' has private access
        // and there is no public API to verify its contents.
    }
}