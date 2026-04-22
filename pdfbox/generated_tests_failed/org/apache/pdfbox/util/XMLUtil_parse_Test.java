package org.apache.pdfbox.util;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;

public class XMLUtil_parse_Test {

    @Test
    void parseValidXmlNsAwareFalse() throws IOException {
        // Scenario: Successfully parses a valid XML stream with namespace awareness set to false.
        // Covers branches: Branch 1, Branch 2b
        // Setup:
        InputStream is = getClass().getClassLoader().getResourceAsStream("log4j2.xml");
        boolean nsAware = false;
        // Method calls:
        Document document = XMLUtil.parse(is, nsAware);
        // Assertions:
        Assertions.assertNotNull(document);
        Assertions.assertEquals("Configuration", document.getDocumentElement().getTagName());
        if (is != null) {
            is.close();
        }
    }

    @Test
    void parseValidXmlNsAwareTrue() throws IOException {
        // Scenario: Successfully parses a valid XML stream with namespace awareness set to true, correctly handling namespaces.
        // Covers branches: Branch 1, Branch 2a
        // Setup:
        InputStream is = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/pdmodel/fdf/xfdf-test-document-annotations.xml");
        boolean nsAware = true;
        // Method calls:
        Document document = XMLUtil.parse(is, nsAware);
        // Assertions:
        Assertions.assertNotNull(document);
        Assertions.assertEquals("xfdf", document.getDocumentElement().getTagName());
        Assertions.assertEquals("http://ns.adobe.com/xfdf/", document.getDocumentElement().getNamespaceURI());
        if (is != null) {
            is.close();
        }
    }

    @Test
    void parseMalformedXmlThrowsIOException() throws Exception {
        // Scenario: Parsing a malformed XML stream (e.g., a PDF file) throws an IOException wrapping a SAXException.
        // Covers branches: Branch 1, Branch 3
        // Setup:
        InputStream is = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        boolean nsAware = false;
        // Method calls: none
        // Assertions:
        Throwable thrown = Assertions.assertThrows(IOException.class, () -> XMLUtil.parse(is, nsAware));
        Assertions.assertInstanceOf(SAXException.class, thrown.getCause());
        // The InputStream 'is' is passed to the lambda. It's assumed that XMLUtil.parse
        // handles closing the stream in case of an exception.
    }

    @Test
    void parseEmptyStreamThrowsIOException() throws Exception {
        // Scenario: Parsing an empty InputStream throws an IOException wrapping a SAXException.
        // Covers branches: Branch 1, Branch 3
        // Setup:
        InputStream is = new ByteArrayInputStream(new byte[0]);
        boolean nsAware = false;
        // Method calls: none
        // Assertions:
        Throwable thrown = Assertions.assertThrows(IOException.class, () -> XMLUtil.parse(is, nsAware));
        Assertions.assertInstanceOf(SAXException.class, thrown.getCause());
        // ByteArrayInputStream does not require explicit closing.
    }

    @Test
    void parseNullInputStreamThrowsNullPointerException() throws Exception {
        // Scenario: Passing a null InputStream to the method throws a NullPointerException.
        // Covers branches: none (NullPointerException is not caught by the method's catch block)
        // Setup:
        InputStream is = null;
        boolean nsAware = false;
        // Method calls: none
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> XMLUtil.parse(is, nsAware));
    }
}