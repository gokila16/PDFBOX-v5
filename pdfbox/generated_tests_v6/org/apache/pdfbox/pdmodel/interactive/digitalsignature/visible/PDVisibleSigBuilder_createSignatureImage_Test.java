package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.awt.image.BufferedImage;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.image.LosslessFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_createSignatureImage_Test {

    @Test
    public void createSignatureImage_happyPath() throws IOException {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder(); // Ensure PDVisibleSigBuilder is correctly imported
        PDDocument template = new PDDocument();
        BufferedImage image = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB); // Example image creation
        Assertions.assertNotNull(instance.createSignatureImage(template, image));
    }

    @Test
    public void createSignatureImage_nullTemplate() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder(); // Ensure PDVisibleSigBuilder is correctly imported
        BufferedImage image = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB); // Example image creation
        Assertions.assertThrows(NullPointerException.class, () -> instance.createSignatureImage((PDDocument) null, image));
    }

    @Test
    public void createSignatureImage_nullImage() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder(); // Ensure PDVisibleSigBuilder is correctly imported
        PDDocument template = new PDDocument();
        Assertions.assertThrows(NullPointerException.class, () -> instance.createSignatureImage(template, (BufferedImage) null));
    }
}