package org.apache.pdfbox.pdmodel.graphics.image;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.Color;
import java.awt.Paint;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.lang.IllegalStateException;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.graphics.image.SampledImageReader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSName;
import java.io.OutputStream;
import org.apache.pdfbox.pdmodel.common.PDStream;

class PDImageXObject_getStencilImage_Test {

    // Test 1: getStencilImage_notStencil_throwsIllegalStateException
    @Test
    void getStencilImage_notStencil_throwsIllegalStateException() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        try {
            COSStream cosStream = new COSStream();
            cosStream.setInt(COSName.WIDTH, 1);
            cosStream.setInt(COSName.HEIGHT, 1);
            cosStream.setItem(COSName.COLORSPACE, COSName.DEVICEGRAY);
            cosStream.setInt(COSName.BITS_PER_COMPONENT, 8);
            cosStream.setBoolean(COSName.IMAGE_MASK, false); // Explicitly not a stencil
            PDStream pdStream = new PDStream(document, cosStream);
            PDImageXObject image = new PDImageXObject(pdStream);
            Paint paint = Color.BLACK;

            // Method calls & Assertions:
            Assertions.assertThrows(IllegalStateException.class, () -> image.getStencilImage(paint));
        } finally {
            document.close();
        }
    }

    // Test 2: getStencilImage_isStencil_returnsBufferedImage
    @Test
    void getStencilImage_isStencil_returnsBufferedImage() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        try {
            COSStream cosStream = new COSStream();
            cosStream.setInt(COSName.WIDTH, 1);
            cosStream.setInt(COSName.HEIGHT, 1);
            cosStream.setInt(COSName.BITS_PER_COMPONENT, 1);
            cosStream.setBoolean(COSName.IMAGE_MASK, true); // Explicitly a stencil

            // Add dummy data for a 1x1 1-bit image
            OutputStream outputStream = cosStream.createOutputStream();
            outputStream.write(0); // A single byte is enough for a 1x1 1-bit image
            outputStream.close();
            
            PDStream pdStream = new PDStream(document, cosStream);
            PDImageXObject image = new PDImageXObject(pdStream);
            Paint paint = Color.BLACK;

            // Method calls:
            BufferedImage result = image.getStencilImage(paint);

            // Assertions:
            Assertions.assertNotNull(result);
            Assertions.assertInstanceOf(BufferedImage.class, result);
            // Further assertions on BufferedImage content (e.g., width, height, type) would require knowledge
            // of SampledImageReader's specific output for the given PDImageXObject and Paint, which is not
            // available without mocking SampledImageReader or having specific test data for it.
        } finally {
            document.close();
        }
    }
}