package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Document;
import java.io.InputStream;
import java.lang.NullPointerException;

public class XMLUtil_getNodeValue_Test
{
    /**
     * Helper method to create an Element from an XML string.
     * Uses fully qualified names for classes not explicitly listed in planned imports
     * to adhere to the strict import rules.
     */
    private Element createElement(String xmlString) throws Exception
    {
        DocumentBuilderFactory dbf = javax.xml.parsers.DocumentBuilderFactory.newInstance();
        DocumentBuilder db = dbf.newDocumentBuilder();
        try (java.io.InputStream is = new java.io.ByteArrayInputStream(xmlString.getBytes(java.nio.charset.StandardCharsets.UTF_8)))
        {
            org.w3c.dom.Document doc = db.parse(is);
            return doc.getDocumentElement();
        }
    }

    @Test
    void getNodeValue_emptyElement() throws Exception
    {
        // Scenario: Verifies that an element with no children returns an empty string.
        // Covers branches: Branch 1 (not-taken path)
        // Setup: Element node = /* Element — XML DOM element, skip */; // Represents `<root/>`
        Element node = createElement("<root/>");
        // Method calls: String result = XMLUtil.getNodeValue(node)
        String result = XMLUtil.getNodeValue(node);
        // Assertions: assertEquals("", result)
        Assertions.assertEquals("", result);
    }

    @Test
    void getNodeValue_elementWithSingleTextNode() throws Exception
    {
        // Scenario: Verifies that an element containing a single text node returns the text content.
        // Covers branches: Branch 1 (taken path), Branch 2 (taken path)
        // Setup: Element node = /* Element — XML DOM element, skip */; // Represents `<root>some text</root>`
        Element node = createElement("<root>some text</root>");
        // Method calls: String result = XMLUtil.getNodeValue(node)
        String result = XMLUtil.getNodeValue(node);
        // Assertions: assertEquals("some text", result)
        Assertions.assertEquals("some text", result);
    }

    @Test
    void getNodeValue_elementWithMultipleTextNodesAndChildElements() throws Exception
    {
        // Scenario: Verifies that an element with mixed content (text nodes interspersed with child elements) concatenates only the text nodes.
        // Covers branches: Branch 1 (taken path), Branch 2 (taken path, not-taken path)
        // Setup: Element node = /* Element — XML DOM element, skip */; // Represents `<root>text1<child/>text2</root>`
        Element node = createElement("<root>text1<child/>text2</root>");
        // Method calls: String result = XMLUtil.getNodeValue(node)
        String result = XMLUtil.getNodeValue(node);
        // Assertions: assertEquals("text1text2", result)
        Assertions.assertEquals("text1text2", result);
    }

    @Test
    void getNodeValue_elementWithChildElementsOnly() throws Exception
    {
        // Scenario: Verifies that an element containing only child elements (no direct text nodes) returns an empty string.
        // Covers branches: Branch 1 (taken path), Branch 2 (not-taken path)
        // Setup: Element node = /* Element — XML DOM element, skip */; // Represents `<root><child1/><child2/></root>`
        Element node = createElement("<root><child1/><child2/></root>");
        // Method calls: String result = XMLUtil.getNodeValue(node)
        String result = XMLUtil.getNodeValue(node);
        // Assertions: assertEquals("", result)
        Assertions.assertEquals("", result);
    }

    @Test
    void getNodeValue_elementWithCDATASection() throws Exception
    {
        // Scenario: Verifies that an element containing a CDATA section returns the CDATA content, as CDATA is typically represented as a Text node in DOM.
        // Covers branches: Branch 1 (taken path), Branch 2 (taken path)
        // Setup: Element node = /* Element — XML DOM element, skip */; // Represents `<root><![CDATA[cdata content]]></root>`
        Element node = createElement("<root><![CDATA[cdata content]]></root>");
        // Method calls: String result = XMLUtil.getNodeValue(node)
        String result = XMLUtil.getNodeValue(node);
        // Assertions: assertEquals("cdata content", result)
        Assertions.assertEquals("cdata content", result);
    }

    @Test
    void getNodeValue_elementWithCommentsOnly() throws Exception
    {
        // Scenario: Verifies that an element containing only comments (which are not Text nodes) returns an empty string.
        // Covers branches: Branch 1 (taken path), Branch 2 (not-taken path)
        // Setup: Element node = /* Element — XML DOM element, skip */; // Represents `<root><!-- a comment --></root>`
        Element node = createElement("<root><!-- a comment --></root>");
        // Method calls: String result = XMLUtil.getNodeValue(node)
        String result = XMLUtil.getNodeValue(node);
        // Assertions: assertEquals("", result)
        Assertions.assertEquals("", result);
    }

    @Test
    void getNodeValue_nullNodeThrowsNullPointerException() throws Exception
    {
        // Scenario: Verifies that passing a null Element to the method throws a NullPointerException.
        // Covers branches: None (exception occurs before branches are reached)
        // Setup: Element node = null;
        Element node = null;
        // Method calls: XMLUtil.getNodeValue(node)
        // Assertions: assertThrows(NullPointerException.class, () -> XMLUtil.getNodeValue(node))
        Assertions.assertThrows(NullPointerException.class, () -> XMLUtil.getNodeValue(node));
    }
}