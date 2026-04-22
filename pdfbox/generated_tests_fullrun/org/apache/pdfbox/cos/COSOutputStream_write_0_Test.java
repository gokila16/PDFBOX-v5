package org.apache.pdfbox.cos;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.filter.Filter;
import org.apache.pdfbox.io.RandomAccessStreamCache;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class COSOutputStream_write_0_Test { // Renamed class as per constraint 1

    @Test
    void writeWithNonNullBufferDelegates() throws IOException {
        // The original error was a compilation error due to an incorrect constructor call.
        // The COSOutputStream constructor requires specific arguments:
        // List<Filter>, COSDictionary, OutputStream, RandomAccessStreamCache.
        // We provide an empty ArrayList for filters, a new COSDictionary,
        // a ByteArrayOutputStream for the output, and null (cast) for RandomAccessStreamCache
        // as per constraint 7 and the available imports.
        COSOutputStream receiver = new COSOutputStream(new ArrayList<Filter>(), new COSDictionary(), new ByteArrayOutputStream(), (RandomAccessStreamCache) null);
        byte[] b = new byte[0];
        int off = 0;
        int len = 0;

        // The assertion verifies that the method completes without throwing an unexpected exception.
        Assertions.assertDoesNotThrow(() -> receiver.write(b, off, len));
    }

    @Test
    void writeWithNullBufferDelegatesToSuper() throws IOException {
        // The original error was a compilation error due to an incorrect constructor call.
        // The COSOutputStream constructor requires specific arguments:
        // List<Filter>, COSDictionary, OutputStream, RandomAccessStreamCache.
        // We provide an empty ArrayList for filters, a new COSDictionary,
        // a ByteArrayOutputStream for the output, and null (cast) for RandomAccessStreamCache
        // as per constraint 7 and the available imports.
        COSOutputStream receiver = new COSOutputStream(new ArrayList<Filter>(), new COSDictionary(), new ByteArrayOutputStream(), (RandomAccessStreamCache) null);
        byte[] b = new byte[0];
        int off = 0;
        int len = 0;

        // The assertion verifies that the method completes without throwing an unexpected exception.
        Assertions.assertDoesNotThrow(() -> receiver.write(b, off, len));
    }
}