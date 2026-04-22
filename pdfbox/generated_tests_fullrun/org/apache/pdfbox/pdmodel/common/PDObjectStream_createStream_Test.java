package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDObjectStream;

public class PDObjectStream_createStream_Test {

    @Test
    void createStreamSuccessfully() throws Exception {
        // Setup
        PDDocument document = new PDDocument();

        // Method calls
        PDObjectStream strm = PDObjectStream.createStream(document);

        // Assertions
        Assertions.assertNotNull(strm, "Returned PDObjectStream should not be null");
        Assertions.assertInstanceOf(PDObjectStream.class, strm, "Returned object should be an instance of PDObjectStream");
    }
}