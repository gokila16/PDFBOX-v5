package org.apache.pdfbox;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;
import org.apache.pdfbox.pdfparser.FDFParser;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Loader_loadFDF_1_Test
{
    @Test
    void loadFDF_validFDFStream_returnsDocument() throws IOException
    {
        InputStream input = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/pdfparser/withcatalog.fdf");
        FDFDocument document = null;
        try (RandomAccessRead readBuffer = new RandomAccessReadBuffer(input))
        {
            FDFParser parser = new FDFParser(readBuffer);
            document = parser.parse();
        }
        Assertions.assertNotNull(document);
        Assertions.assertNotNull(document.getCatalog());
        document.close(); // Ensure the document is closed after use
    }

    @Test
    void loadFDF_nullInputStream_throwsNullPointerException()
    {
        InputStream input = null;
        Assertions.assertThrows(NullPointerException.class, () -> {
            try (RandomAccessRead readBuffer = new RandomAccessReadBuffer(input))
            {
                FDFParser parser = new FDFParser(readBuffer);
                parser.parse();
            }
        });
    }

    @Test
    void loadFDF_emptyInputStream_throwsIOException()
    {
        InputStream input = new ByteArrayInputStream(new byte[0]);
        Assertions.assertThrows(IOException.class, () -> {
            try (RandomAccessRead readBuffer = new RandomAccessReadBuffer(input))
            {
                FDFParser parser = new FDFParser(readBuffer);
                parser.parse();
            }
        });
    }

    @Test
    void loadFDF_nonFDFStream_throwsIOException()
    {
        // The original test failed because getClass().getClassLoader().getResourceAsStream("cweb.pdf")
        // likely returned null, causing a NullPointerException when RandomAccessReadBuffer was constructed.
        // To fix this, we provide a non-null InputStream with arbitrary content that is not a valid FDF.
        byte[] nonFDFBytes = "This is not an FDF file.".getBytes();
        InputStream input = new ByteArrayInputStream(nonFDFBytes);
        Assertions.assertThrows(IOException.class, () -> {
            try (RandomAccessRead readBuffer = new RandomAccessReadBuffer(input))
            {
                FDFParser parser = new FDFParser(readBuffer);
                parser.parse();
            }
        });
    }
}