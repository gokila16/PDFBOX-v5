package org.apache.pdfbox.cos;

import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class COSStream_createRawInputStream_Test {

    private COSStream cosStream;

    @Test
    void createRawInputStream_happyPath() throws IOException, URISyntaxException {
        cosStream = new COSStream();
        // Assuming the method to write data is called writeData
        // Correcting the method call to use the appropriate method for writing data
        InputStream dataStream = getClass().getClassLoader().getResourceAsStream("validDataFile");
        cosStream.writeData(dataStream);
        InputStream inputStream = cosStream.createRawInputStream();
        assertNotNull(inputStream);
    }

    @Test
    void createRawInputStream_noDataWritten() throws Exception {
        cosStream = new COSStream();
        IOException exception = assertThrows(IOException.class, () -> cosStream.createRawInputStream());
        assertEquals("Create InputStream called without data being written before to stream.", exception.getMessage());
    }

    @Test
    void createRawInputStream_streamWriterOpen() throws Exception {
        cosStream = new COSStream();
        cosStream.setStreamWriterOpen(true);
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> cosStream.createRawInputStream());
        assertEquals("Cannot read while there is an open stream writer", exception.getMessage());
    }
}