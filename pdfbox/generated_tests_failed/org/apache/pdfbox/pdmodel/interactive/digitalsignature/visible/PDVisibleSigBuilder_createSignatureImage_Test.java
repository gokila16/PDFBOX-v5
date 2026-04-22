package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.ByteArrayOutputStream; // Added import for ByteArrayOutputStream
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_createSignatureImage_Test {

    @Test
    void createSignatureImage_successfulCreation() throws IOException {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument template = new PDDocument();
        BufferedImage image = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);

        Assertions.assertDoesNotThrow(() -> instance.createSignatureImage(template, image));
        
        // Clean up the document created in the test
        template.close();
    }

    @Test
    void createSignatureImage_throwsIOExceptionWhenLosslessFactoryFails() {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument template = new PDDocument();
        try {
            // To reliably trigger an IOException when operating on a closed document,
            // the document's internal structures often need to be initialized first,
            // for example, by saving it. Then, closing it should make subsequent
            // write operations fail with an IOException.
            try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                template.save(baos); // Initialize internal structures by saving
            }
            template.close(); // Then close the document
        } catch (IOException e) {
            Assertions.fail("Failed to setup PDDocument for IOException test: " + e.getMessage());
        }
        BufferedImage image = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);

        Assertions.assertThrows(IOException.class, () -> instance.createSignatureImage(template, image));
    }
}