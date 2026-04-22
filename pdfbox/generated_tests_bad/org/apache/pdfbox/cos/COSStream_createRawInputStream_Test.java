package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URISyntaxException;

import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.io.RandomAccessInputStream;
import org.apache.pdfbox.io.RandomAccessStreamCache; // Added import for RandomAccessStreamCache

public class COSStream_createRawInputStream_Test
{
    @Test
    void createRawInputStream_throwsIllegalStateExceptionWhenClosed()
    {
        COSDocument document = new COSDocument();
        COSStream stream = new COSStream(document.getStreamCache());
        stream.close();
        Assertions.assertThrows(IllegalStateException.class, () -> stream.createRawInputStream());
    }

    @Test
    void createRawInputStream_throwsIllegalStateExceptionWhenWriting() throws IOException
    {
        COSDocument document = new COSDocument();
        COSStream stream = new COSStream(document.getStreamCache());
        OutputStream os = stream.createOutputStream();
        Assertions.assertThrows(IllegalStateException.class, () -> stream.createRawInputStream());
        os.close(); // Close the stream to avoid resource leaks in case of test failure
    }

    @Test
    void createRawInputStream_throwsIOExceptionWhenNoData()
    {
        COSDocument document = new COSDocument();
        COSStream stream = new COSStream(document.getStreamCache());
        Assertions.assertThrows(IOException.class, () -> stream.createRawInputStream());
    }

    @Test
    void createRawInputStream_returnsInputStreamWhenInitializedWithInputStream() throws IOException, URISyntaxException
    {
        COSDocument document = new COSDocument();
        File testFile = new File(getClass().getClassLoader().getResource("input/hello3.pdf").toURI());
        InputStream fileInputStream = new FileInputStream(testFile);
        COSStream stream = new COSStream(document.getStreamCache(), fileInputStream);
        fileInputStream.close();
        byte[] expectedData = IOUtils.toByteArray(new FileInputStream(testFile));

        InputStream rawInputStream = stream.createRawInputStream();
        byte[] actualData = IOUtils.toByteArray(rawInputStream);
        rawInputStream.close();

        Assertions.assertNotNull(rawInputStream);
        Assertions.assertTrue(rawInputStream instanceof RandomAccessInputStream);
        Assertions.assertArrayEquals(expectedData, actualData);
    }

    @Test
    void createRawInputStream_returnsInputStreamWhenDataWritten() throws IOException
    {
        COSDocument document = new COSDocument();
        COSStream stream = new COSStream(document.getStreamCache());
        OutputStream os = stream.createOutputStream();
        byte[] testData = new byte[]{0x01, 0x02, 0x03, 0x04, 0x05};
        os.write(testData);
        os.close();

        InputStream rawInputStream = stream.createRawInputStream();
        byte[] actualData = IOUtils.toByteArray(rawInputStream);
        rawInputStream.close();

        Assertions.assertNotNull(rawInputStream);
        Assertions.assertTrue(rawInputStream instanceof RandomAccessInputStream);
        Assertions.assertArrayEquals(testData, actualData);
    }
}