package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.SAXException;

public class XMLUtil_getNodeValue_Test {

    @Test
    void getNodeValue_elementWithSingleTextNode_returnsText() throws ParserConfigurationException, IOException, SAXException {
        String xmlString = "<root>Hello</root>";
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        InputStream is = new ByteArrayInputStream(xmlString.getBytes(StandardCharsets.UTF_8));
        Document doc = builder.parse(is);
        Element node = doc.getDocumentElement();
        String result = XMLUtil.getNodeValue(node);
        assertEquals("Hello", result);
    }

    @Test
    void getNodeValue_elementWithMultipleTextNodes_returnsConcatenatedText() throws ParserConfigurationException, IOException, SAXException {
        String xmlString = "<root>Text1<child/>Text2</root>";
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        InputStream is = new ByteArrayInputStream(xmlString.getBytes(StandardCharsets.UTF_8));
        Document doc = builder.parse(is);
        Element node = doc.getDocumentElement();
        String result = XMLUtil.getNodeValue(node);
        assertEquals("Text1Text2", result);
    }

    @Test
    void getNodeValue_elementWithNoChildren_returnsEmptyString() throws ParserConfigurationException, IOException, SAXException {
        String xmlString = "<root/>";
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        InputStream is = new ByteArrayInputStream(xmlString.getBytes(StandardCharsets.UTF_8));
        Document doc = builder.parse(is);
        Element node = doc.getDocumentElement();
        String result = XMLUtil.getNodeValue(node);
        assertEquals("", result);
    }

    @Test
    void getNodeValue_elementWithChildElementsOnly_returnsEmptyString() throws ParserConfigurationException, IOException, SAXException {
        String xmlString = "<root><child1/><child2/></root>";
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        InputStream is = new ByteArrayInputStream(xmlString.getBytes(StandardCharsets.UTF_8));
        Document doc = builder.parse(is);
        Element node = doc.getDocumentElement();
        String result = XMLUtil.getNodeValue(node);
        assertEquals("", result);
    }

    @Test
    void getNodeValue_elementWithMixedContent_returnsOnlyDirectText() throws ParserConfigurationException, IOException, SAXException {
        String xmlString = "<root>Before<bold>Bold Text</bold>After</root>";
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        InputStream is = new ByteArrayInputStream(xmlString.getBytes(StandardCharsets.UTF_8));
        Document doc = builder.parse(is);
        Element node = doc.getDocumentElement();
        String result = XMLUtil.getNodeValue(node);
        assertEquals("BeforeAfter", result);
    }

    @Test
    void getNodeValue_elementWithCdataSection_returnsCdataContent() throws ParserConfigurationException, IOException, SAXException {
        String xmlString = "<root><![CDATA[Some <text> with markup]]></root>";
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        InputStream is = new ByteArrayInputStream(xmlString.getBytes(StandardCharsets.UTF_8));
        Document doc = builder.parse(is);
        Element node = doc.getDocumentElement();
        String result = XMLUtil.getNodeValue(node);
        assertEquals("Some <text> with markup", result);
    }

    @Test
    void getNodeValue_elementWithWhitespaceTextNode_returnsWhitespace() throws ParserConfigurationException, IOException, SAXException {
        String xmlString = "<root>   </root>";
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        InputStream is = new ByteArrayInputStream(xmlString.getBytes(StandardCharsets.UTF_8));
        Document doc = builder.parse(is);
        Element node = doc.getDocumentElement();
        String result = XMLUtil.getNodeValue(node);
        assertEquals("   ", result);
    }

    @Test
    void getNodeValue_nullNode_throwsNullPointerException() {
        Element node = null;
        assertThrows(NullPointerException.class, () -> XMLUtil.getNodeValue(node));
    }
}