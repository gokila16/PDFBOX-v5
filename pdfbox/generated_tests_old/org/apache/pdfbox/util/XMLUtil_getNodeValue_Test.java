package org.apache.pdfbox.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

public class XMLUtil_getNodeValue_Test {

    @Test
    public void testGetNodeValue_withTextNodes() throws Exception {
        // Arrange: Create a sample XML document
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.newDocument();

        // Create an element with text nodes
        Element rootElement = document.createElement("root");
        document.appendChild(rootElement);
        
        Node textNode1 = document.createTextNode("Hello, ");
        Node textNode2 = document.createTextNode("World!");
        rootElement.appendChild(textNode1);
        rootElement.appendChild(textNode2);

        // Act: Call the method under test
        String result = XMLUtil.getNodeValue(rootElement);

        // Assert: Verify the result is as expected
        assertEquals("Hello, World!", result, "The node value should concatenate text nodes correctly.");
    }

    @Test
    public void testGetNodeValue_withNoTextNodes() throws Exception {
        // Arrange: Create a sample XML document
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.newDocument();

        // Create an element with no text nodes
        Element rootElement = document.createElement("root");
        document.appendChild(rootElement);

        // Act: Call the method under test
        String result = XMLUtil.getNodeValue(rootElement);

        // Assert: Verify the result is as expected
        assertEquals("", result, "The node value should be empty when there are no text nodes.");
    }

    @Test
    public void testGetNodeValue_withMixedContent() throws Exception {
        // Arrange: Create a sample XML document
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.newDocument();

        // Create an element with mixed content
        Element rootElement = document.createElement("root");
        document.appendChild(rootElement);
        
        Node textNode1 = document.createTextNode("Hello, ");
        Node textNode2 = document.createTextNode("PDFBox!");
        Node commentNode = document.createComment("This is a comment");
        rootElement.appendChild(textNode1);
        rootElement.appendChild(commentNode);
        rootElement.appendChild(textNode2);

        // Act: Call the method under test
        String result = XMLUtil.getNodeValue(rootElement);

        // Assert: Verify the result is as expected
        assertEquals("Hello, PDFBox!", result, "The node value should ignore comment nodes and concatenate text nodes.");
    }
}