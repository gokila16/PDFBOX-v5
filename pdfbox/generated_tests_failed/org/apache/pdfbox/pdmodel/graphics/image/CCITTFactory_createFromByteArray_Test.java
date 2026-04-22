package org.apache.pdfbox.pdmodel.graphics.image;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.image.CCITTFactory;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CCITTFactory_createFromByteArray_Test {

    @Test
    public void createFromByteArrayWithValidTiff() throws IOException, URISyntaxException {
        // Setup:
        PDDocument document = new PDDocument();
        byte[] byteArray = Files.readAllBytes(Paths.get(getClass().getClassLoader().getResource("ccitt_group4.tif").toURI()));
        int number = 0;

        // Method calls:
        PDImageXObject image = CCITTFactory.createFromByteArray(document, byteArray, number);

        // Assertions:
        assertNotNull(image);
        assertEquals(1, image.getBitsPerComponent());
        assertNotNull(image.getColorSpace());
        document.close();
    }

    @Test
    public void createFromByteArrayWithInvalidTiffDataThrowsIOException() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        byte[] byteArray = new byte[] { 0x01, 0x02, 0x03, 0x04 }; // Malformed TIFF data
        int number = 0;

        // Method calls:
        assertThrows(IOException.class, () -> CCITTFactory.createFromByteArray(document, byteArray, number));
        
        // Cleanup:
        document.close();
    }
}