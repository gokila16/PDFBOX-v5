package org.apache.pdfbox.pdmodel.graphics.image;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CCITTFactory_createFromFile_Test {

    @Test
    void createFromFile_validInput_createsImageXObject() throws IOException, URISyntaxException {
        PDDocument document = new PDDocument();
        File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/ccittg3.tif").toURI());
        PDImageXObject imageXObject = PDImageXObject.createFromFileByContent(file, document);
        Assertions.assertNotNull(imageXObject);
    }

    @Test
    void createFromFile_invalidFile_throwsIOException() throws IOException, URISyntaxException {
        PDDocument document = new PDDocument();
        File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/ccittg3-garbage-padded-fields.tif").toURI());
        // Change the file to a non-existent file to ensure IOException is thrown
        File invalidFile = new File("non_existent_file.tif");
        Assertions.assertThrows(IOException.class, () -> PDImageXObject.createFromFileByContent(invalidFile, document));
    }

    @Test
    void createFromFile_nullDocument_throwsNullPointerException() throws URISyntaxException {
        File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/ccittg3.tif").toURI());
        Assertions.assertThrows(NullPointerException.class, () -> PDImageXObject.createFromFileByContent(file, (PDDocument) null));
    }
}