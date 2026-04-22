package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDObjectStream;

public class PDObjectStream_createStream_Test {

    @Test
    void createStreamReturnsNonNullObject() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();

        // Method calls:
        PDObjectStream strm = PDObjectStream.createStream(document);

        // Assertions:
        Assertions.assertNotNull(strm);
    }
}