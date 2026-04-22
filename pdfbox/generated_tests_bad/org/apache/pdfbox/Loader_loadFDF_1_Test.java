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
        // returned null, leading to a NullPointerException when RandomAccessReadBuffer was initialized.
        // To correctly test for IOException with a non-FDF stream, we provide a non-null
        // InputStream containing arbitrary data that is not a valid FDF document.
        InputStream input = new ByteArrayInputStream("This is not an FDF document.".getBytes());
        Assertions.assertThrows(IOException.class, () -> {
            try (RandomAccessRead readBuffer = new RandomAccessReadBuffer(input))
            {
                FDFParser parser = new FDFParser(readBuffer);
                parser.parse();
            }
        });
    }
}