package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdfwriter.compress.CompressParameters;

public class PDDocument_save_1_Test // Renamed class as per strict constraint
{
    @Test
    void saveThrowsOnClosedDocument() throws URISyntaxException, IOException
    {
        // The error "cannot find symbol: method load(java.io.File,java.lang.String)" indicates that
        // PDDocument.load does not have an overload that accepts a File and a String (for password).
        // Assuming "hello3.pdf" is not encrypted, the password argument is unnecessary.
        PDDocument document = PDDocument.load(new File(getClass().getClassLoader().getResource("input/hello3.pdf").toURI()));
        document.close();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        CompressParameters compressParameters = CompressParameters.DEFAULT_COMPRESSION;
        Assertions.assertThrows(IOException.class, () -> document.save(outputStream, compressParameters));
    }

    @Test
    void saveWithNullCompressParameters() throws URISyntaxException, IOException
    {
        // Corrected PDDocument.load call
        PDDocument document = PDDocument.load(new File(getClass().getClassLoader().getResource("input/hello3.pdf").toURI()));
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        CompressParameters compressParameters = null;
        document.save(outputStream, compressParameters);
        Assertions.assertTrue(outputStream.size() > 0);
        // The error "cannot find symbol: method load(java.io.ByteArrayInputStream,java.lang.String)" indicates that
        // PDDocument.load does not have an overload that accepts a ByteArrayInputStream and a String.
        // Corrected PDDocument.load call
        PDDocument loadedDocument = PDDocument.load(new ByteArrayInputStream(outputStream.toByteArray()));
        Assertions.assertNotNull(loadedDocument);
        Assertions.assertEquals(document.getNumberOfPages(), loadedDocument.getNumberOfPages());
        loadedDocument.close();
        document.close();
    }

    @Test
    void saveWithNoCompression() throws URISyntaxException, IOException
    {
        // Corrected PDDocument.load call
        PDDocument document = PDDocument.load(new File(getClass().getClassLoader().getResource("input/hello3.pdf").toURI()));
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        CompressParameters compressParameters = CompressParameters.NO_COMPRESSION;
        document.save(outputStream, compressParameters);
        Assertions.assertTrue(outputStream.size() > 0);
        // Corrected PDDocument.load call
        PDDocument loadedDocument = PDDocument.load(new ByteArrayInputStream(outputStream.toByteArray()));
        Assertions.assertNotNull(loadedDocument);
        Assertions.assertEquals(document.getNumberOfPages(), loadedDocument.getNumberOfPages());
        loadedDocument.close();
        document.close();
    }

    @Test
    void saveWithDefaultCompression() throws URISyntaxException, IOException
    {
        // Corrected PDDocument.load call
        PDDocument document = PDDocument.load(new File(getClass().getClassLoader().getResource("input/hello3.pdf").toURI()));
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        CompressParameters compressParameters = CompressParameters.DEFAULT_COMPRESSION;
        document.save(outputStream, compressParameters);
        Assertions.assertTrue(outputStream.size() > 0);
        // Corrected PDDocument.load call
        PDDocument loadedDocument = PDDocument.load(new ByteArrayInputStream(outputStream.toByteArray()));
        Assertions.assertNotNull(loadedDocument);
        Assertions.assertEquals(document.getNumberOfPages(), loadedDocument.getNumberOfPages());
        loadedDocument.close();
        document.close();
    }

    @Test
    void saveThrowsIOExceptionFromOutputStream() throws URISyntaxException, IOException
    {
        // Corrected PDDocument.load call
        PDDocument document = PDDocument.load(new File(getClass().getClassLoader().getResource("input/hello3.pdf").toURI()));
        OutputStream faultyOutputStream = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                throw new IOException("Simulated write error");
            }
        };
        CompressParameters compressParameters = CompressParameters.DEFAULT_COMPRESSION;
        Assertions.assertThrows(IOException.class, () -> document.save(faultyOutputStream, compressParameters));
        document.close();
    }
}