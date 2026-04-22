package org.apache.pdfbox;

import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.apache.pdfbox.pdfparser.FDFParser;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.net.URISyntaxException;
import java.io.File;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessReadBuffer;

public class Loader_loadFDF_1_Test {

    public static FDFDocument loadFDF(InputStream input) throws IOException {
        try (RandomAccessRead readBuffer = new RandomAccessReadBuffer(input)) {
            FDFParser parser = new FDFParser(readBuffer);
            return parser.parse();
        }
    }

    @Test
    public void loadFDFDocumentSuccessfully() throws IOException, URISyntaxException {
        InputStream input = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/pdfparser/withcatalog.fdf");
        assertNotNull(input, "InputStream should not be null");
        assertDoesNotThrow(() -> {
            FDFDocument document = loadFDF(input);
            assertNotNull(document, "FDFDocument should not be null");
        });
    }

    @Test
    public void loadFDFDocumentIOException() throws Exception {
        InputStream input = new InputStream() {
            public int read() throws IOException {
                throw new IOException("Test IOException");
            }
        };
        assertThrows(IOException.class, () -> loadFDF(input));
    }
}