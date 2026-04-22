package org.apache.pdfbox.filter;

import java.util.zip.Deflater;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Filter_getCompressionLevel_Test {

    @Test
    public void happyPathDefaultCompressionLevel() throws Exception {
        Assertions.assertEquals(Deflater.DEFAULT_COMPRESSION, Filter.getCompressionLevel());
    }

    @Test
    public void happyPathCustomCompressionLevel() throws Exception {
        System.setProperty("org.apache.pdfbox.filter.deflatelevel", "5");
        Assertions.assertEquals(5, Filter.getCompressionLevel());
    }

    @Test
    public void edgeCaseInvalidCompressionLevel() throws Exception {
        System.setProperty("org.apache.pdfbox.filter.deflatelevel", "invalid");
        Assertions.assertEquals(Deflater.DEFAULT_COMPRESSION, Filter.getCompressionLevel());
    }
}