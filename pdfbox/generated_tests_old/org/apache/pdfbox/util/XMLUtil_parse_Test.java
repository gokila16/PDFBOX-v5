package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class XMLUtil_parse_Test {

    @Test
    public void testParse_ValidXML_ReturnsDocument() throws IOException {
        // Arrange
        String xmlContent = "<root><child>Test</child></root>";
        InputStream inputStream = new ByteArrayInputStream(xmlContent.getBytes());
        boolean namespaceAware = false;

        // Act
        Document document = XMLUtil.parse(inputStream, namespaceAware);

        // Assert
        assertNotNull(document, "The parsed document should not be null.");
        assertEquals("root", document.getDocumentElement().getNodeName(), "The root element name should be 'root'.");
    }

    @Test
    public void testParse_ValidXML_WithNamespace_ReturnsDocument() throws IOException {
        // Arrange
        String xmlContent = "<root xmlns='http://example.com'><child>Test</child></root>";
        InputStream inputStream = new ByteArrayInputStream(xmlContent.getBytes());
        boolean namespaceAware = true;

        // Act
        Document document = XMLUtil.parse(inputStream, namespaceAware);

        // Assert
        assertNotNull(document, "The parsed document should not be null.");
        assertEquals("root", document.getDocumentElement().getNodeName(), "The root element name should be 'root'.");
        assertEquals("http://example.com", document.getDocumentElement().getNamespaceURI(), "The namespace URI should match.");
    }

    @Test
    public void testParse_InvalidXML_ThrowsIOException() {
        // Arrange
        String invalidXmlContent = "<root><child>Test</child>"; // Missing closing tag for <root>
        InputStream inputStream = new ByteArrayInputStream(invalidXmlContent.getBytes());
        boolean namespaceAware = false;

        // Act & Assert
        IOException thrown = org.junit.jupiter.api.Assertions.assertThrows(IOException.class, () -> {
            XMLUtil.parse(inputStream, namespaceAware);
        });
        assertEquals("Premature end of file.", thrown.getMessage(), "The exception message should indicate a parsing error.");
    }
}