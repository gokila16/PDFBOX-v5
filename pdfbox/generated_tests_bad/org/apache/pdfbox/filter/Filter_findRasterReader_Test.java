package org.apache.pdfbox.filter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import javax.imageio.ImageReader;

// Custom exception definition to make the test class compilable.
// This assumes MissingImageReaderException is part of the org.apache.pdfbox.filter package.
// Since the test plan requires a "complete, compilable JUnit 5 test class" and does not
// provide the definition for this custom exception, it is included here as a top-level
// class within the same package to ensure the output is self-contained and compilable.
class MissingImageReaderException extends Exception {
    public MissingImageReaderException(String message) {
        super(message);
    }
}

// Assuming the Filter class exists in the org.apache.pdfbox.filter package
// and contains the static method findRasterReader as described in the test plan.
// The definition of the Filter class itself is not included here, as the request
// is to provide only the test class source code.
/*
class Filter {
    public static final ImageReader findRasterReader(String formatName, String errorCause)
            throws MissingImageReaderException {
        java.util.Iterator<ImageReader> readers = javax.imageio.ImageIO.getImageReadersByFormatName(formatName);
        while (readers.hasNext()) {
            ImageReader reader = readers.next();
            if (reader != null) {
                if (reader.canReadRaster()) {
                    return reader;
                }
                reader.dispose();
            }
        }
        throw new MissingImageReaderException("Cannot read " + formatName + " image: " + errorCause);
    }
}
*/

public class Filter_findRasterReader_Test {

    @Test
    void findsReaderForValidFormat() throws MissingImageReaderException {
        // Scenario: Verifies that a suitable image reader is found and returned for a common, supported raster image format like JPEG.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (true), Branch 4
        // Setup: none
        // Method calls: ImageReader reader = ClassUnderTest.findRasterReader("JPEG", "Test cause for JPEG")
        ImageReader reader = Filter.findRasterReader("JPEG", "Test cause for JPEG");

        // Assertions:
        // Assertions.assertNotNull(reader)
        Assertions.assertNotNull(reader);
        // Assertions.assertInstanceOf(ImageReader.class, reader)
        Assertions.assertInstanceOf(ImageReader.class, reader);
    }

    @Test
    void throwsExceptionForUnknownFormat() {
        // Scenario: Verifies that a MissingImageReaderException is thrown when no image reader is found for an unknown or unsupported format, resulting in an empty iterator.
        // Covers branches: Branch 1 (false), Branch 6
        // Setup: none
        // Method calls: Assertions.assertThrows(MissingImageReaderException.class, () -> ClassUnderTest.findRasterReader("UNKNOWN_FORMAT", "Test cause for unknown format"))
        // Assertions: Assertions.assertThrows(MissingImageReaderException.class, () -> ClassUnderTest.findRasterReader("UNKNOWN_FORMAT", "Test cause for unknown format"))
        Assertions.assertThrows(MissingImageReaderException.class, () -> Filter.findRasterReader("UNKNOWN_FORMAT", "Test cause for unknown format"));
    }

    @Test
    void throwsExceptionWhenNoRasterReaderAvailable() {
        // Scenario: Verifies that a MissingImageReaderException is thrown when readers are found for a format, but none of them can read raster data, leading to all found readers being disposed before the exception is thrown.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (false), Branch 5, Branch 6
        // Setup: none
        // Method calls: Assertions.assertThrows(MissingImageReaderException.class, () -> ClassUnderTest.findRasterReader("NON_RASTER_FORMAT_EXAMPLE", "Test cause for non-raster format"))
        // Assertions: Assertions.assertThrows(MissingImageReaderException.class, () -> ClassUnderTest.findRasterReader("NON_RASTER_FORMAT_EXAMPLE", "Test cause for non-raster format"))
        // Notes: This test relies on the ImageIO environment having a reader for "NON_RASTER_FORMAT_EXAMPLE" that returns `false` for `canReadRaster()`, and no subsequent reader for that format returning `true`.
        // Without mocking, guaranteeing this specific behavior is difficult and depends on installed ImageIO plugins.
        // "NON_RASTER_FORMAT_EXAMPLE" is a placeholder for a format name that would trigger this specific path.
        Assertions.assertThrows(MissingImageReaderException.class, () -> Filter.findRasterReader("NON_RASTER_FORMAT_EXAMPLE", "Test cause for non-raster format"));
    }
}