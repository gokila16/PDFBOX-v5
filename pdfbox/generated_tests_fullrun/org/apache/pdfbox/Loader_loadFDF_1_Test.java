package org.apache.pdfbox;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.NullPointerException;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// Assuming Loader class exists in org.apache.pdfbox and has the method:
// public static FDFDocument loadFDF(InputStream input) throws IOException
// And it internally uses RandomAccessReadBuffer and FDFParser.

public class Loader_loadFDF_1_Test
{
    @Test
    void loadFDF_validFDFDocument_returnsFDFDocument() throws IOException
    {
        // Setup: InputStream input = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/pdfparser/withcatalog.fdf");
        InputStream input = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/pdfparser/withcatalog.fdf");
        
        // Method calls: FDFDocument result = Loader.loadFDF(input);
        FDFDocument result = Loader.loadFDF(input);
        
        // Assertions: Assertions.assertNotNull(result); Assertions.assertNotNull(result.getCatalog()); result.close();
        Assertions.assertNotNull(result);
        Assertions.assertNotNull(result.getCatalog());
        result.close();
    }

    @Test
    void loadFDF_invalidFDFDocument_throwsIOException()
    {
        // Setup: InputStream input = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        InputStream input = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        
        // Method calls: Assertions.assertThrows(IOException.class, () -> Loader.loadFDF(input));
        // Assertions: Assertions.assertThrows(IOException.class, () -> Loader.loadFDF(input));
        Assertions.assertThrows(IOException.class, () -> Loader.loadFDF(input));
    }

    @Test
    void loadFDF_emptyInputStream_throwsIOException()
    {
        // Setup: InputStream input = new ByteArrayInputStream(new byte[0]);
        InputStream input = new ByteArrayInputStream(new byte[0]);
        
        // Method calls: Assertions.assertThrows(IOException.class, () -> Loader.loadFDF(input));
        // Assertions: Assertions.assertThrows(IOException.class, () -> Loader.loadFDF(input));
        Assertions.assertThrows(IOException.class, () -> Loader.loadFDF(input));
    }

    @Test
    void loadFDF_nullInputStream_throwsNullPointerException()
    {
        // Setup: InputStream input = null;
        InputStream input = null;
        
        // Method calls: Assertions.assertThrows(NullPointerException.class, () -> Loader.loadFDF(input));
        // Assertions: Assertions.assertThrows(NullPointerException.class, () -> Loader.loadFDF(input));
        Assertions.assertThrows(NullPointerException.class, () -> Loader.loadFDF(input));
    }
}