package org.apache.pdfbox.pdmodel.graphics.image;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.util.filetypedetector.FileType;
import org.apache.pdfbox.util.filetypedetector.FileTypeDetector;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject; // Added import for PDImageXObject
import org.apache.pdfbox.pdmodel.graphics.image.JPEGFactory; // Added import for JPEGFactory
import org.apache.pdfbox.pdmodel.graphics.image.PNGConverter; // Added import for PNGConverter
import org.apache.pdfbox.pdmodel.graphics.image.LosslessFactory; // Added import for LosslessFactory
import org.apache.pdfbox.pdmodel.graphics.image.CCITTFactory; // Added import for CCITTFactory

public class PDImageXObject_createFromByteArray_Test {

    @Test
    public void createFromByteArray_happyPath_jpegImage() throws IOException, URISyntaxException {
        PDDocument document = new PDDocument();
        String resourcePath = getClass().getClassLoader().getResource("valid_image.jpg").toURI().toString();
        byte[] byteArray = Files.readAllBytes(Paths.get(resourcePath));
        String name = "valid_image.jpg";
        PDImageXObject image = PDImageXObject.createFromByteArray(document, byteArray, name);
        Assertions.assertNotNull(image);
    }

    @Test
    public void createFromByteArray_unsupportedImageType() throws IOException, URISyntaxException {
        PDDocument document = new PDDocument();
        String resourcePath = getClass().getClassLoader().getResource("unsupported_image.txt").toURI().toString();
        byte[] byteArray = Files.readAllBytes(Paths.get(resourcePath));
        String name = "unsupported_image.txt";
        Assertions.assertThrows(IllegalArgumentException.class, () -> PDImageXObject.createFromByteArray(document, byteArray, name));
    }

    @Test
    public void createFromByteArray_nullByteArray() throws IOException {
        PDDocument document = new PDDocument();
        byte[] byteArray = null;
        String name = "null_image";
        Assertions.assertThrows(NullPointerException.class, () -> PDImageXObject.createFromByteArray(document, byteArray, name));
    }
}