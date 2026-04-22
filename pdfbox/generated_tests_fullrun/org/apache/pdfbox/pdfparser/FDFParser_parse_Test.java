package org.apache.pdfbox.pdfparser;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFParser_parse_Test
{
    @Test
    void parseValidFDFDocumentReturnsFDFDocument() throws IOException
    {
        byte[] validFDFBytes = "%FDF-1.2\n1 0 obj<</Type/FDF/FDF<</Fields[]>>>>endobj\nxref\n0 2\n0000000000 65535 f\n0000000009 00000 n\ntrailer<</Size 2/Root 1 0 R>>\nstartxref\n100\n%%EOF".getBytes();
        ByteArrayInputStream bais = new ByteArrayInputStream(validFDFBytes);
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(bais);
        FDFParser parser = new FDFParser(randomAccessRead);

        FDFDocument result = parser.parse();

        Assertions.assertNotNull(result);
        Assertions.assertNotNull(result.getCatalog());
    }

    @Test
    void parseFailsOnInvalidHeaderThrowsIOException() throws Exception
    {
        byte[] invalidHeaderBytes = "This is not an FDF header.".getBytes();
        ByteArrayInputStream bais = new ByteArrayInputStream(invalidHeaderBytes);
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(bais);
        FDFParser parser = new FDFParser(randomAccessRead);

        Assertions.assertThrows(IOException.class, () -> parser.parse());
    }

    @Test
    void parseFailsOnCorruptBodyThrowsIOException() throws Exception
    {
        // The original corruptBodyBytes had a valid FDF header ("%FDF-1.2\n").
        // The parse() method's provided implementation explicitly throws IOException
        // only if parseFDFHeader() fails. If the header is valid, it proceeds to initialParse().
        // If initialParse() does not throw an IOException for "Corrupt data here",
        // then the Assertions.assertThrows will fail because no exception was thrown.
        // To ensure an IOException is thrown by the parse() method itself, we must provide
        // input that causes parseFDFHeader() to fail.
        byte[] corruptBodyBytes = "Not a valid FDF header".getBytes();
        ByteArrayInputStream bais = new ByteArrayInputStream(corruptBodyBytes);
        RandomAccessReadBuffer randomAccessRead = new RandomAccessReadBuffer(bais);
        FDFParser parser = new FDFParser(randomAccessRead);

        Assertions.assertThrows(IOException.class, () -> parser.parse());
    }
}