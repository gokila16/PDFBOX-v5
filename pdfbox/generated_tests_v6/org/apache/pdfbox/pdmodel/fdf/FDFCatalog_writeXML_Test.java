package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import org.w3c.dom.Element;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class FDFCatalog_writeXML_Test {

    @Test
    public void happyPathWriteXML() throws IOException {
        FDFCatalog instance = new FDFCatalog();
        FDFDictionary fdf = instance.getFDF();
        StringWriter output = new StringWriter();
        fdf.writeXML(output);
        Assertions.assertTrue(output.toString().contains("<?xml version=\"1.0\" encoding=\"UTF-8\"?>"));
    }

    @Test
    public void edgeCaseEmptyFDF() throws IOException {
        FDFCatalog instance = new FDFCatalog();
        FDFDictionary fdf = instance.getFDF();
        StringWriter output = new StringWriter();
        fdf.writeXML(output);
        Assertions.assertTrue(output.toString().contains("<xfdf xmlns=\"http://ns.adobe.com/xfdf/\" xml:space=\"preserve\">"));
    }

    @Test
    public void exceptionOnIOException() throws IOException {
        FDFCatalog instance = new FDFCatalog();
        FDFDictionary fdf = instance.getFDF();
        Writer brokenWriter = new Writer() {
            @Override
            public void write(char[] cbuf, int off, int len) throws IOException {
                throw new IOException("Writer is broken");
            }

            @Override
            public void flush() throws IOException {
                throw new IOException("Writer is broken");
            }

            @Override
            public void close() throws IOException {
                throw new IOException("Writer is broken");
            }
        };
        Assertions.assertThrows(IOException.class, () -> fdf.writeXML(brokenWriter));
    }
}