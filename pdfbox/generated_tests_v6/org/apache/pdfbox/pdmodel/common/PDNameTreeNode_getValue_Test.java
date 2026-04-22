package org.apache.pdfbox.pdmodel.common;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDNameTreeNode_getValue_Test {

    private static final Log LOG = LogFactory.getLog(PDNameTreeNode_getValue_Test.class);

    @Test
    public void testGetValueWithValidName() throws Exception {
        LinkedHashMap<String, String> names = new LinkedHashMap<>();
        String testValue = "testValue";
        names.put("testName", testValue);
        PDNameTreeNode<String> childNode = new PDNameTreeNode<String>() {
            @Override
            public Map<String, String> getNames() {
                return names;
            }
        };
        childNode.setUpperLimit("testName");
        childNode.setLowerLimit("testName");
        String result = childNode.getValue("testName");
        Assertions.assertEquals(testValue, result);
    }

    @Test
    public void testGetValueWithNullNamesAndKids() throws Exception {
        PDNameTreeNode<String> instance = new PDNameTreeNode<String>() {
            @Override
            public Map<String, String> getNames() {
                return null;
            }
        };
        String result = instance.getValue("anyName");
        Assertions.assertNull(result);
    }

    @Test
    public void testGetValueWithIOException() throws IOException {
        PDNameTreeNode<String> instance = new PDNameTreeNode<String>() {
            @Override
            public Map<String, String> getNames() throws IOException {
                throw new IOException("Simulated IOException");
            }
        };
        Assertions.assertThrows(IOException.class, () -> instance.getValue("anyName"));
    }
}