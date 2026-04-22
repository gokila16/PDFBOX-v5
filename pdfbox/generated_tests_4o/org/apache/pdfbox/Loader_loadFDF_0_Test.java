package org.apache.pdfbox;

import java.io.File;
import java.io.IOException;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.io.RandomAccessReadBufferedFile;
import org.apache.pdfbox.pdfparser.FDFParser;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.net.URISyntaxException;

public class Loader_loadFDF_0_Test {

    public static FDFDocument loadFDF(File file) throws IOException {
        RandomAccessReadBufferedFile raFile = null;
        try {
            raFile = new RandomAccessReadBufferedFile(file);
            FDFParser parser = new FDFParser(raFile);
            return parser.parse();
        } catch (IOException ioe) {
            IOUtils.closeQuietly(raFile);
            throw ioe;
        }
    }

    @Test
    public void loadFDFDocumentSuccessfully() throws IOException, URISyntaxException {
        File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdfparser/withcatalog.fdf").toURI());
        FDFDocument document = loadFDF(file);
        Assertions.assertNotNull(document);
    }

    @Test
    public void handleIOExceptionGracefully() throws IOException {
        File file = File.createTempFile("invalid", ".fdf");
        Assertions.assertThrows(IOException.class, () -> loadFDF(file));
    }
}