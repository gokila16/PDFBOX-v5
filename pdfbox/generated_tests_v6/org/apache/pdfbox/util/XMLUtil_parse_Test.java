package org.apache.pdfbox.util;

import java.io.InputStream;
import java.io.IOException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.FactoryConfigurationError;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayInputStream;

class XMLUtil_parse_Test {

    @Test
    void parseValidXmlDocument() throws IOException {
        InputStream is = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        boolean nsAware = false;
        Document document = XMLUtil.parse(is, nsAware);
        Assertions.assertNotNull(document, "The parsed document should not be null.");
    }

    @Test
    void parseInvalidXmlDocument() throws IOException {
        InputStream is = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/pdfparser/MissingCatalog.pdf");
        boolean nsAware = false;
        Assertions.assertThrows(IOException.class, () -> XMLUtil.parse(is, nsAware), "Expected IOException when parsing an invalid XML document.");
    }

    @Test
    void parseEmptyInputStream() throws IOException {
        InputStream is = new ByteArrayInputStream(new byte[0]);
        boolean nsAware = false;
        Assertions.assertThrows(IOException.class, () -> XMLUtil.parse(is, nsAware), "Expected IOException when parsing an empty InputStream.");
    }
}