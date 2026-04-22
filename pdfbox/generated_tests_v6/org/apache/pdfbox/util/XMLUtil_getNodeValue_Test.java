package org.apache.pdfbox.util;

import java.io.IOException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.FactoryConfigurationError;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;
import org.xml.sax.SAXException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class XMLUtil_getNodeValue_Test {

    @Test
    public void testGetNodeValueWithTextNodes() throws ParserConfigurationException, SAXException, IOException, URISyntaxException {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(getClass().getClassLoader().getResource("validElement.xml").toURI().toString());
        Element node = (Element) document.getDocumentElement().getElementsByTagName("testElement").item(0);
        String result = XMLUtil.getNodeValue(node);
        Assertions.assertEquals("Expected text value", result);
    }

    @Test
    public void testGetNodeValueWithNoTextNodes() throws ParserConfigurationException, SAXException, IOException, URISyntaxException {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(getClass().getClassLoader().getResource("emptyElement.xml").toURI().toString());
        Element node = (Element) document.getDocumentElement().getElementsByTagName("emptyElement").item(0);
        String result = XMLUtil.getNodeValue(node);
        Assertions.assertEquals("", result);
    }

    @Test
    public void testGetNodeValueWithNullNode() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> XMLUtil.getNodeValue((Element) null));
    }
}