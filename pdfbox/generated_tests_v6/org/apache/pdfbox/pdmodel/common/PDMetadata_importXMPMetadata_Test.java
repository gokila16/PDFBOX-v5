package org.apache.pdfbox.pdmodel.common;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDMetadata_importXMPMetadata_Test {

    @Test
    void importXMPMetadata_happyPath() throws IOException {
        PDDocument document = new PDDocument();
        PDMetadata instance = new PDMetadata(document);
        byte[] xmp = new byte[0];
        Assertions.assertDoesNotThrow(() -> instance.importXMPMetadata(xmp));
    }

    @Test
    void importXMPMetadata_emptyArray() throws IOException {
        PDDocument document = new PDDocument();
        PDMetadata instance = new PDMetadata(document);
        byte[] xmp = new byte[0];
        Assertions.assertDoesNotThrow(() -> instance.importXMPMetadata(xmp));
    }

    @Test
    void importXMPMetadata_nullInput() throws Exception {
        PDDocument document = new PDDocument();
        PDMetadata instance = new PDMetadata(document);
        byte[] xmp = null; // TODO: construct valid input
        Assertions.assertThrows(NullPointerException.class, () -> instance.importXMPMetadata(xmp));
    }
}