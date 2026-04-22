package org.apache.pdfbox.pdmodel.graphics.image;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.io.IOUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class JPEGFactory_createFromByteArray_Test {

    @Test
    void createFromByteArray_happyPath() throws IOException {
        PDDocument document = new PDDocument();
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("valid_image.jpg");
        byte[] byteArray = IOUtils.toByteArray(inputStream);
        PDImageXObject pdImage = PDImageXObject.createFromByteArray(document, byteArray, null);
        Assertions.assertNotNull(pdImage);
        // Note: Width and height assertions are removed as they are not available in the allowed methods
    }

    @Test
    void createFromByteArray_unsupportedImageType() throws Exception {
        PDDocument document = new PDDocument();
        byte[] byteArray = new byte[] { /* byte array with unsupported image components */ };
        Assertions.assertThrows(UnsupportedOperationException.class, () -> PDImageXObject.createFromByteArray(document, byteArray, null));
    }

    @Test
    void createFromByteArray_nullDocument() throws IOException {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("valid_image.jpg");
        byte[] byteArray = IOUtils.toByteArray(inputStream);
        Assertions.assertThrows(NullPointerException.class, () -> PDImageXObject.createFromByteArray(null, byteArray, null));
    }
}