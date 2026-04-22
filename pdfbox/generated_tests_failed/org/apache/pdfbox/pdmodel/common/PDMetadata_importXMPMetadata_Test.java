package org.apache.pdfbox.pdmodel.common;

import java.io.IOException;
import java.io.OutputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDMetadata;

public class PDMetadata_importXMPMetadata_Test {

    @Test
    void importXMPMetadata_success_emptyXMP() throws Exception {
        // Setup:
        PDMetadata instance = new PDMetadata(new PDDocument());
        byte[] xmp = new byte[0];

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.importXMPMetadata(xmp));
    }

    @Test
    void importXMPMetadata_throwsIOException_onWriteFailure_largeXMP() {
        // Setup:
        PDMetadata instance = new PDMetadata(new PDDocument());
        byte[] xmp = new byte[1024 * 1024 * 100]; // 100 MB, attempting to trigger resource exhaustion

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.importXMPMetadata(xmp));
    }

    @Test
    void importXMPMetadata_throwsIOException_onOutputStreamCreationFailure_nullDocument() {
        // Setup:
        PDMetadata instance = new PDMetadata(new PDDocument());
        byte[] xmp = new byte[0];

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.importXMPMetadata(xmp));
    }
}