package org.apache.pdfbox.pdmodel.graphics.image;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.cos.COSName;

public class PDImageXObject_createFromFileByContent_Test {

    @Test
    void createFromFileByContent_jpegFile_returnsPDImageXObject() throws IOException, URISyntaxException {
        PDDocument document = null;
        try {
            File jpegFile = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/jpeg.jpg").toURI());
            document = new PDDocument();
            PDImageXObject image = PDImageXObject.createFromFileByContent(jpegFile, document);
            Assertions.assertNotNull(image);
            Assertions.assertEquals(COSName.DCT_DECODE, image.getFilter());
        } finally {
            if (document != null) {
                document.close();
            }
        }
    }

    @Test
    void createFromFileByContent_ccittTiffFile_returnsPDImageXObject() throws IOException, URISyntaxException {
        PDDocument document = null;
        try {
            File tiffFile = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/ccittg3.tif").toURI());
            document = new PDDocument();
            PDImageXObject image = PDImageXObject.createFromFileByContent(tiffFile, document);
            Assertions.assertNotNull(image);
            Assertions.assertEquals(COSName.CCITTFAX_DECODE, image.getFilter());
        } finally {
            if (document != null) {
                document.close();
            }
        }
    }

    @Test
    void createFromFileByContent_lzwTiffFile_fallsBackToPngProcessing() throws IOException, URISyntaxException {
        PDDocument document = null;
        try {
            File lzwTiffFile = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/lzw.tif").toURI());
            document = new PDDocument();
            PDImageXObject image = PDImageXObject.createFromFileByContent(lzwTiffFile, document);
            Assertions.assertNotNull(image);
            Assertions.assertEquals(COSName.FLATE_DECODE, image.getFilter());
        } finally {
            if (document != null) {
                document.close();
            }
        }
    }

    @Test
    void createFromFileByContent_pngFile_returnsPDImageXObject() throws IOException, URISyntaxException {
        PDDocument document = null;
        try {
            File pngFile = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/png.png").toURI());
            document = new PDDocument();
            PDImageXObject image = PDImageXObject.createFromFileByContent(pngFile, document);
            Assertions.assertNotNull(image);
            Assertions.assertEquals(COSName.FLATE_DECODE, image.getFilter());
        } finally {
            if (document != null) {
                document.close();
            }
        }
    }

    @Test
    void createFromFileByContent_gifFile_returnsPDImageXObject() throws IOException, URISyntaxException {
        PDDocument document = null;
        try {
            File gifFile = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/gif.gif").toURI());
            document = new PDDocument();
            PDImageXObject image = PDImageXObject.createFromFileByContent(gifFile, document);
            Assertions.assertNotNull(image);
            Assertions.assertEquals(COSName.FLATE_DECODE, image.getFilter());
        } finally {
            if (document != null) {
                document.close();
            }
        }
    }

    @Test
    void createFromFileByContent_nonExistentFile_throwsIOException() throws IOException {
        PDDocument document = null;
        try {
            File nonExistentFile = new File("non_existent_file_for_test.jpg");
            final PDDocument finalDocument = new PDDocument(); // Make document effectively final for lambda
            document = finalDocument; // Assign to outer variable for finally block
            Assertions.assertThrows(IOException.class, () -> PDImageXObject.createFromFileByContent(nonExistentFile, finalDocument));
        } finally {
            if (document != null) {
                document.close();
            }
        }
    }

    @Test
    void createFromFileByContent_unsupportedFileType_throwsIllegalArgumentException() throws IOException, URISyntaxException {
        PDDocument document = null;
        try {
            File pdfFile = new File(getClass().getClassLoader().getResource("input/hello3.pdf").toURI());
            final PDDocument finalDocument = new PDDocument(); // Make document effectively final for lambda
            document = finalDocument; // Assign to outer variable for finally block
            Assertions.assertThrows(IllegalArgumentException.class, () -> PDImageXObject.createFromFileByContent(pdfFile, finalDocument));
        } finally {
            if (document != null) {
                document.close();
            }
        }
    }
}