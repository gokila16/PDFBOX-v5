package org.apache.pdfbox.pdmodel.graphics.image;

import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class PDImageXObject_createFromByteArray_Test {

    @Test
    void createFromByteArray_unknownFileType_throwsIllegalArgumentException() throws IOException {
        PDDocument document = new PDDocument();
        byte[] byteArray = new byte[] {0x01, 0x02, 0x03, 0x04}; // Random bytes for unknown type
        String name = "unknown.bin";
        
        assertThrows(IllegalArgumentException.class, () -> PDImageXObject.createFromByteArray(document, byteArray, name));
    }

    @Test
    void createFromByteArray_validJpeg_returnsPDImageXObject() throws IOException {
        PDDocument document = new PDDocument();
        byte[] byteArray;
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("jpeg_image.jpg")) {
            if (is == null) {
                throw new IOException("Test resource 'jpeg_image.jpg' not found.");
            }
            byteArray = IOUtils.toByteArray(is);
        }
        String name = "jpeg_image.jpg";
        
        PDImageXObject result = PDImageXObject.createFromByteArray(document, byteArray, name);
        
        assertNotNull(result);
        assertInstanceOf(PDImageXObject.class, result);
    }

    @Test
    void createFromByteArray_validPngDirectConversion_returnsPDImageXObject() throws IOException {
        PDDocument document = new PDDocument();
        byte[] byteArray;
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("png_image_direct_convertible.png")) {
            if (is == null) {
                throw new IOException("Test resource 'png_image_direct_convertible.png' not found.");
            }
            byteArray = IOUtils.toByteArray(is);
        }
        String name = "png_image_direct_convertible.png";
        
        PDImageXObject result = PDImageXObject.createFromByteArray(document, byteArray, name);
        
        assertNotNull(result);
        assertInstanceOf(PDImageXObject.class, result);
    }

    @Test
    void createFromByteArray_validTiffCcitt_returnsPDImageXObject() throws IOException {
        PDDocument document = new PDDocument();
        byte[] byteArray;
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("ccitt_tiff_image.tif")) {
            if (is == null) {
                throw new IOException("Test resource 'ccitt_tiff_image.tif' not found.");
            }
            byteArray = IOUtils.toByteArray(is);
        }
        String name = "ccitt_tiff_image.tif";
        
        PDImageXObject result = PDImageXObject.createFromByteArray(document, byteArray, name);
        
        assertNotNull(result);
        assertInstanceOf(PDImageXObject.class, result);
    }

    @Test
    void createFromByteArray_tiffCcittFailsFallbackToImageIO_returnsPDImageXObject() throws IOException {
        PDDocument document = new PDDocument();
        byte[] byteArray;
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("non_ccitt_tiff_image.tif")) {
            if (is == null) {
                throw new IOException("Test resource 'non_ccitt_tiff_image.tif' not found.");
            }
            byteArray = IOUtils.toByteArray(is);
        }
        String name = "non_ccitt_tiff_image.tif";
        
        PDImageXObject result = PDImageXObject.createFromByteArray(document, byteArray, name);
        
        assertNotNull(result);
        assertInstanceOf(PDImageXObject.class, result);
    }

    @Test
    void createFromByteArray_validBmp_returnsPDImageXObject() throws IOException {
        PDDocument document = new PDDocument();
        byte[] byteArray;
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("bmp_image.bmp")) {
            if (is == null) {
                throw new IOException("Test resource 'bmp_image.bmp' not found.");
            }
            byteArray = IOUtils.toByteArray(is);
        }
        String name = "bmp_image.bmp";
        
        PDImageXObject result = PDImageXObject.createFromByteArray(document, byteArray, name);
        
        assertNotNull(result);
        assertInstanceOf(PDImageXObject.class, result);
    }

    @Test
    void createFromByteArray_validGif_returnsPDImageXObject() throws IOException {
        PDDocument document = new PDDocument();
        byte[] byteArray;
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("gif_image.gif")) {
            if (is == null) {
                throw new IOException("Test resource 'gif_image.gif' not found.");
            }
            byteArray = IOUtils.toByteArray(is);
        }
        String name = "gif_image.gif";
        
        PDImageXObject result = PDImageXObject.createFromByteArray(document, byteArray, name);
        
        assertNotNull(result);
        assertInstanceOf(PDImageXObject.class, result);
    }

    @Test
    void createFromByteArray_pngDirectConversionFailsFallbackToImageIO_returnsPDImageXObject() throws IOException {
        PDDocument document = new PDDocument();
        byte[] byteArray;
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("png_image_force_fallback.png")) {
            if (is == null) {
                throw new IOException("Test resource 'png_image_force_fallback.png' not found.");
            }
            byteArray = IOUtils.toByteArray(is);
        }
        String name = "png_image_force_fallback.png";
        
        PDImageXObject result = PDImageXObject.createFromByteArray(document, byteArray, name);
        
        assertNotNull(result);
        assertInstanceOf(PDImageXObject.class, result);
    }

    @Test
    void createFromByteArray_unhandledSupportedFileType_throwsIllegalArgumentException() throws IOException {
        PDDocument document = new PDDocument();
        byte[] byteArray;
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("webp_image.webp")) {
            if (is == null) {
                throw new IOException("Test resource 'webp_image.webp' not found.");
            }
            byteArray = IOUtils.toByteArray(is);
        }
        String name = "webp_image.webp";
        
        assertThrows(IllegalArgumentException.class, () -> PDImageXObject.createFromByteArray(document, byteArray, name));
    }
}