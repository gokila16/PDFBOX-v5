package org.apache.pdfbox.pdmodel.graphics.image;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDDocument;

import java.io.IOException;

public class PDImageXObject_getBitsPerComponent_Test {

    @Test
    @DisplayName("Verifies that getBitsPerComponent returns 1 when the image is a stencil.")
    void getBitsPerComponentWhenStencilIsTrue() throws IOException {
        PDDocument document = new PDDocument();
        COSStream cosStream = new COSStream();
        PDImageXObject imageXObject = new PDImageXObject(document, cosStream);
        imageXObject.setStencil(true);
        int result = imageXObject.getBitsPerComponent();
        Assertions.assertEquals(1, result);
        document.close();
    }

    @Test
    @DisplayName("Verifies that getBitsPerComponent returns the explicitly set value when not a stencil and BITS_PER_COMPONENT is present.")
    void getBitsPerComponentWhenNotStencilAndBitsPerComponentIsSet() throws IOException {
        PDDocument document = new PDDocument();
        COSStream cosStream = new COSStream();
        PDImageXObject imageXObject = new PDImageXObject(document, cosStream);
        imageXObject.setStencil(false);
        imageXObject.setBitsPerComponent(8);
        int result = imageXObject.getBitsPerComponent();
        Assertions.assertEquals(8, result);
        document.close();
    }

    @Test
    @DisplayName("Verifies that getBitsPerComponent returns the default value (0) when not a stencil and BITS_PER_COMPONENT is not explicitly set.")
    void getBitsPerComponentWhenNotStencilAndBitsPerComponentIsNotSet() throws IOException {
        PDDocument document = new PDDocument();
        COSStream cosStream = new COSStream();
        PDImageXObject imageXObject = new PDImageXObject(document, cosStream);
        imageXObject.setStencil(false);
        // Do not call setBitsPerComponent, so it should return the default (0)
        int result = imageXObject.getBitsPerComponent();
        Assertions.assertEquals(0, result);
        document.close();
    }
}