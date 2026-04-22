package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.InputStream;
import java.io.IOException;
import org.w3c.dom.Document;

public class XMLUtil_parse_Test {

    @Test
    void testParsePdfAsXmlThrowsIOException() throws Exception {
        InputStream is = null;
        try {
            // Parameter 1: InputStream is
            // Construction: InputStream is = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
            is = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
            assertNotNull(is, "Test resource 'cweb.pdf' not found. Ensure 'cweb.pdf' is in the test resources.");

            // Parameter 2: boolean nsAware
            // Construction: boolean nsAware = false;
            boolean nsAware = false;

            // The XMLUtil.parse method expects XML content.
            // Providing a PDF file ("cweb.pdf") will result in a SAX parsing error,
            // which the method catches and re-throws as an IOException.
            assertThrows(IOException.class, () -> {
                XMLUtil.parse(is, nsAware);
            }, "Parsing a PDF file as XML should throw an IOException due to SAX parsing error.");

        } finally {
            if (is != null) {
                try {
                    is.close();
                } catch (IOException e) {
                    // Ignore, or log if necessary, as the primary assertion is about the parse method's exception.
                }
            }
        }
    }

    @Test
    void testParseNullInputStreamThrowsIllegalArgumentException() throws Exception {
        boolean nsAware = false;
        // DocumentBuilder.parse(null) is specified to throw IllegalArgumentException.
        // The XMLUtil.parse method does not catch IllegalArgumentException, so it should propagate.
        assertThrows(IllegalArgumentException.class, () -> {
            XMLUtil.parse((InputStream) null, nsAware);
        }, "Parsing with a null InputStream should throw IllegalArgumentException.");
    }
}