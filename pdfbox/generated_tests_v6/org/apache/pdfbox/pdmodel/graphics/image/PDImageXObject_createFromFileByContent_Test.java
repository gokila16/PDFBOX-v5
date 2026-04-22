package org.apache.pdfbox.pdmodel.graphics.image;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.util.filetypedetector.FileType;
import org.apache.pdfbox.util.filetypedetector.FileTypeDetector;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDImageXObject_createFromFileByContent_Test {

    @Test
    public void createFromFileByContent_validJpgFile_createsPDImageXObject() throws IOException, URISyntaxException {
        PDDocument doc = new PDDocument();
        File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/jpeg.jpg").toURI());
        org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject imageXObject = org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject.createFromFileByContent(file, doc);
        Assertions.assertNotNull(imageXObject);
    }

    @Test
    public void createFromFileByContent_invalidFileType_throwsIllegalArgumentException() throws IOException, URISyntaxException {
        PDDocument doc = new PDDocument();
        File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/gif.gif").toURI());
        Assertions.assertThrows(IllegalArgumentException.class, () -> org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject.createFromFileByContent(file, doc));
    }

    @Test
    public void createFromFileByContent_emptyFile_throwsIOException() throws IOException {
        PDDocument doc = new PDDocument();
        File file = File.createTempFile("empty", ".jpg");
        Assertions.assertThrows(IOException.class, () -> org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject.createFromFileByContent(file, doc));
    }
}