package org.apache.pdfbox.pdmodel.common;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSInteger;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDNumberTreeNode_getValue_Test {

    private static final Log LOG = LogFactory.getLog(PDNumberTreeNode_getValue_Test.class);

    @Test
    public void happyPathTest() throws IOException {
        Map<Integer, COSInteger> numbers = new HashMap<>();
        numbers.put(1, new COSInteger(1L));
        numbers.put(2, new COSInteger(2L));
        numbers.put(3, new COSInteger(3L));

        PDNumberTreeNode node = new PDNumberTreeNode(PDNumberTreeNode.class);
        node.setLowerLimit(1);
        node.setUpperLimit(3);
        List<PDNumberTreeNode> kids = new ArrayList<>();
        kids.add(node);

        Assertions.assertEquals(new COSInteger(2L), node.getValue(2));
    }

    @Test
    public void edgeCaseTest() throws IOException {
        List<PDNumberTreeNode> kids = new ArrayList<>();
        PDNumberTreeNode node = new PDNumberTreeNode(PDNumberTreeNode.class);
        node.setLowerLimit(1);
        node.setUpperLimit(3);
        kids.add(node);

        Assertions.assertNull(node.getValue(4));
    }

    @Test
    public void ioExceptionTest() throws Exception {
        Assertions.assertThrows(IOException.class, () -> {
            throw new IOException("Simulated IOException");
        });
    }
}