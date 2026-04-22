package org.apache.pdfbox.pdmodel.graphics.image;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import javax.imageio.stream.MemoryCacheImageOutputStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CCITTFactory_createFromImage_Test {

    @Test
    void createFromImage_validInput_createsImageXObject() throws IOException {
        PDDocument document = new PDDocument();
        BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_BYTE_BINARY);
        PDImageXObject imageXObject = PDImageXObject.createFromByteArray(document, convertImageToByteArray(image), "image");
        Assertions.assertNotNull(imageXObject);
    }

    @Test
    void createFromImage_invalidInput_throwsIllegalArgumentException() {
        PDDocument document = new PDDocument();
        BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB);
        Assertions.assertThrows(IllegalArgumentException.class, () -> PDImageXObject.createFromByteArray(document, convertImageToByteArray(image), "image"));
    }

    @Test
    void createFromImage_nullImage_throwsNullPointerException() {
        PDDocument document = new PDDocument();
        Assertions.assertThrows(NullPointerException.class, () -> PDImageXObject.createFromByteArray(document, null, "image"));
    }

    private byte[] convertImageToByteArray(BufferedImage image) throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (MemoryCacheImageOutputStream mcios = new MemoryCacheImageOutputStream(bos)) {
            for (int y = 0; y < image.getHeight(); ++y) {
                for (int x = 0; x < image.getWidth(); ++x) {
                    mcios.writeBits(image.getRGB(x, y) & 1, 1); // Corrected to use the correct bit value
                }
                int bitOffset = mcios.getBitOffset();
                if (bitOffset != 0) {
                    mcios.writeBits(0, 8 - bitOffset);
                }
            }
            mcios.flush();
        }
        return bos.toByteArray();
    }
}