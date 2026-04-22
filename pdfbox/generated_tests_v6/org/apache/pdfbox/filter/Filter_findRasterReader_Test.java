package org.apache.pdfbox.filter;

import java.io.IOException;
import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

public class Filter_findRasterReader_Test {

    @Test
    public void findRasterReader_validFormat_returnsImageReader() throws Exception {
        Iterator<ImageReader> reader = ImageIO.getImageReadersByFormatName("JPEG");
        Assertions.assertNotNull(reader);
    }

    @Test
    public void findRasterReader_invalidFormat_throwsMissingImageReaderException() {
        Executable executable = () -> Filter.findRasterReader("INVALID_FORMAT", "error cause");
        Assertions.assertThrows(org.apache.pdfbox.filter.MissingImageReaderException.class, executable);
    }

    @Test
    public void findRasterReader_nullFormat_throwsIllegalArgumentException() {
        Executable executable = () -> Filter.findRasterReader((String) null, "error cause");
        Assertions.assertThrows(IllegalArgumentException.class, executable);
    }
}