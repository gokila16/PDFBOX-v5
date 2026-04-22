package org.apache.pdfbox.pdfparser;

import java.io.IOException;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessFile;

public class FDFParser_parse_Test {

    @Test
    public void parseHappyPath() throws IOException, URISyntaxException {
        RandomAccessRead raFile = new RandomAccessFile(getClass().getClassLoader().getResource("validFDF.fdf").toURI());
        FDFParser instance = new FDFParser(raFile);
        FDFDocument result = instance.parse();
        Assertions.assertNotNull(result);
        Assertions.assertNotNull(result.getCatalog());
    }

    @Test
    public void parseHeaderMissingVersionInfo() throws IOException, URISyntaxException {
        RandomAccessRead raFile = new RandomAccessFile(getClass().getClassLoader().getResource("headerMissingVersion.fdf").toURI());
        FDFParser instance = new FDFParser(raFile);
        IOException exception = Assertions.assertThrows(IOException.class, () -> instance.parse());
        Assertions.assertEquals("Error: Header doesn't contain versioninfo", exception.getMessage());
    }

    @Test
    public void parseCorruptData() throws IOException, URISyntaxException {
        RandomAccessRead raFile = new RandomAccessFile(getClass().getClassLoader().getResource("corruptFDF.fdf").toURI());
        FDFParser instance = new FDFParser(raFile);
        IOException exception = Assertions.assertThrows(IOException.class, () -> instance.parse());
        Assertions.assertTrue(exception.getMessage().contains("corrupt data"));
    }
}