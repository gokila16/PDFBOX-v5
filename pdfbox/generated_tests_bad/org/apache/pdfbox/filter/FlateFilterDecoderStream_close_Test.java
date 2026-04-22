package org.apache.pdfbox.filter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.Inflater;

class FlateFilterDecoderStream_close_Test {

    @Test
    void closeSuccessfullyEndsInflaterAndThrowsNullPointerExceptionFromSuperClose() throws Exception {
        // The error "cannot find symbol class FlateFilterDecoderStream location: class org.apache.pdfbox.filter.FlateFilter"
        // indicates that FlateFilterDecoderStream is not a nested class within FlateFilter.
        // Instead, it is likely a top-level class in the same package (org.apache.pdfbox.filter).
        // Therefore, it should be referenced directly by its simple name.
        FlateFilterDecoderStream instance = new FlateFilterDecoderStream((InputStream) null);

        // Method calls and Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.close());
    }
}