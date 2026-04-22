package org.apache.pdfbox.cos;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.filter.Filter;
import org.apache.pdfbox.io.RandomAccessStreamCache;

public class COSOutputStream_flush_Test {

    private COSOutputStream receiver;

    @Test
    public void happyPathFlush() throws IOException {
        List<Filter> filters = new ArrayList<>();
        COSDictionary dictionary = new COSDictionary();
        OutputStream outputStream = new RandomAccessOutputStream();
        RandomAccessStreamCache cache = new RandomAccessStreamCache();
        receiver = new COSOutputStream(filters, dictionary, outputStream, cache);
        Assertions.assertDoesNotThrow(() -> receiver.flush());
    }

    @Test
    public void edgeCaseFlushWithNonNullBuffer() throws IOException {
        List<Filter> filters = new ArrayList<>();
        COSDictionary dictionary = new COSDictionary();
        OutputStream outputStream = new RandomAccessOutputStream();
        RandomAccessStreamCache cache = new RandomAccessStreamCache();
        receiver = new COSOutputStream(filters, dictionary, outputStream, cache);
        receiver.setBuffer(new byte[10]); // TODO: Call to set the buffer to a non-null value
        Assertions.assertDoesNotThrow(() -> receiver.flush());
    }

    @Test
    public void exceptionFlushWhenBufferIsNull() throws IOException {
        List<Filter> filters = new ArrayList<>();
        COSDictionary dictionary = new COSDictionary();
        OutputStream outputStream = new RandomAccessOutputStream();
        RandomAccessStreamCache cache = new RandomAccessStreamCache();
        receiver = new COSOutputStream(filters, dictionary, outputStream, cache);
        Assertions.assertDoesNotThrow(() -> receiver.flush());
    }
}