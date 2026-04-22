package org.apache.pdfbox.filter;

import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Filter_findImageReader_Test {

    public static final ImageReader findImageReader(String formatName, String errorCause)
            throws MissingImageReaderException {
        Iterator<ImageReader> readers = ImageIO.getImageReadersByFormatName(formatName);
        while (readers.hasNext()) {
            ImageReader reader = readers.next();
            if (reader != null) {
                return reader;
            }
        }
        throw new MissingImageReaderException("Cannot read " + formatName + " image: " + errorCause);
    }

    @Test
    public void findImageReader_happyPath() throws Exception {
        ImageReader reader = ImageIO.getImageReadersByFormatName("JBIG2").next();
        Assertions.assertNotNull(reader);
    }

    @Test
    public void findImageReader_invalidFormat() throws Exception {
        Assertions.assertThrows(MissingImageReaderException.class, () -> findImageReader("UnsupportedFormat", "Format not supported"));
    }

    @Test
    public void findImageReader_nullFormat() throws Exception {
        Assertions.assertThrows(IllegalArgumentException.class, () -> findImageReader((String) null, "Error cause"));
    }
}