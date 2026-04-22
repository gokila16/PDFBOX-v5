package org.apache.pdfbox.pdmodel.graphics.image;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class CCITTFactory_createFromByteArray_Test {

    @Test
    public void createFromByteArray_happyPath() throws IOException, URISyntaxException {
        PDDocument document = new PDDocument();
        byte[] byteArray = loadResourceAsByteArray("valid_image.tiff"); // Replace with actual resource name
        String name = "image"; // Changed from int to String
        PDImageXObject imageXObject = PDImageXObject.createFromByteArray(document, byteArray, name);
        Assertions.assertNotNull(imageXObject);
    }

    @Test
    public void createFromByteArray_invalidTIFF() throws IOException, URISyntaxException {
        PDDocument document = new PDDocument();
        byte[] byteArray = loadResourceAsByteArray("invalid_image.tiff"); // Replace with actual resource name
        String name = "image"; // Changed from int to String
        Assertions.assertThrows(IOException.class, () -> PDImageXObject.createFromByteArray(document, byteArray, name));
    }

    @Test
    public void createFromByteArray_nullDocument() throws IOException, URISyntaxException {
        byte[] byteArray = loadResourceAsByteArray("valid_image.tiff"); // Replace with actual resource name
        String name = "image"; // Changed from int to String
        Assertions.assertThrows(NullPointerException.class, () -> PDImageXObject.createFromByteArray((PDDocument) null, byteArray, name));
    }

    private byte[] loadResourceAsByteArray(String resourceName) throws IOException, URISyntaxException {
        File file = new File(getClass().getClassLoader().getResource(resourceName).toURI());
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (ByteArrayInputStream bais = new ByteArrayInputStream(java.nio.file.Files.readAllBytes(file.toPath()))) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = bais.read(buffer)) != -1) {
                baos.write(buffer, 0, bytesRead);
            }
        }
        return baos.toByteArray();
    }
}