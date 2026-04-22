package org.apache.pdfbox.pdmodel.graphics.image;

import java.io.File;
import java.io.IOException;
import java.awt.image.BufferedImage;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.graphics.image.JPEGFactory;
import org.apache.pdfbox.pdmodel.graphics.image.CCITTFactory;
import org.apache.pdfbox.pdmodel.graphics.image.LosslessFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.net.URISyntaxException;

public class PDImageXObject_createFromFileByExtension_Test {

    @Test
    public void createFromFileByExtension_validJpgFile_createsPDImageXObject() throws IOException, URISyntaxException {
        PDDocument doc = new PDDocument();
        File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/jpeg.jpg").toURI());
        PDImageXObject imageXObject = PDImageXObject.createFromFileByExtension(file, doc);
        Assertions.assertNotNull(imageXObject);
    }

    @Test
    public void createFromFileByExtension_invalidFileType_throwsIllegalArgumentException() throws IOException, URISyntaxException {
        PDDocument doc = new PDDocument();
        File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/gif.gif").toURI());
        Assertions.assertThrows(IllegalArgumentException.class, () -> PDImageXObject.createFromFileByExtension(new File("invalidFile.txt"), doc));
        // The following line is corrected to ensure it tests an unsupported file type
        Assertions.assertThrows(IllegalArgumentException.class, () -> PDImageXObject.createFromFileByExtension(new File("unsupportedFile.xyz"), doc));
    }

    @Test
    public void createFromFileByExtension_emptyFile_throwsIOException() throws IOException {
        PDDocument doc = new PDDocument();
        File file = File.createTempFile("emptyFile", ".jpg");
        Assertions.assertThrows(IOException.class, () -> PDImageXObject.createFromFileByExtension(file, doc));
    }
}