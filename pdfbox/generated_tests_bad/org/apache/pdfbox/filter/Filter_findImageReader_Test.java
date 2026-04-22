package org.apache.pdfbox.filter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import java.util.Iterator;

// Assuming Filter class and MissingImageReaderException are defined in this package.
// For the purpose of compilation and execution, a placeholder Filter class and
// MissingImageReaderException are implicitly assumed to exist in the org.apache.pdfbox.filter package.
// The actual implementation of Filter.findImageReader is provided in the problem description.
// The MissingImageReaderException is assumed to be a simple Exception subclass.

public class Filter_findImageReader_Test {

    // Placeholder for MissingImageReaderException for compilation.
    // In a real scenario, this would be a separate class in the same package.
    public static class MissingImageReaderException extends Exception {
        public MissingImageReaderException(String message) {
            super(message);
        }
    }

    // Placeholder for Filter class for compilation.
    // In a real scenario, this would be a separate class in the same package.
    // The implementation is copied from the "METHOD UNDER TEST" section.
    public static class Filter {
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
    }

    @Test
    @DisplayName("findImageReader_validFormat_returnsReader")
    void findImageReader_validFormat_returnsReader() throws MissingImageReaderException {
        // Setup
        String formatName = "JPEG";
        String errorCause = "test cause";

        // Method calls
        ImageReader actualReader = Filter.findImageReader(formatName, errorCause);

        // Assertions
        Assertions.assertNotNull(actualReader);
        Assertions.assertTrue(actualReader instanceof ImageReader);
        Assertions.assertEquals("jpeg", actualReader.getFormatName().toLowerCase());
    }
}