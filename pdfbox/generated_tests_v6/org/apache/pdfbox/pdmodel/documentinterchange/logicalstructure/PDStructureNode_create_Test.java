package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDStructureNode_create_Test {

    @Test
    public void createValidStructTreeRoot() throws Exception {
        COSDictionary node = new COSDictionary();
        node.setName(COSName.TYPE, "StructTreeRoot");
        PDStructureNode result = PDStructureNode.create(node);
        Assertions.assertTrue(result instanceof PDStructureTreeRoot);
    }

    @Test
    public void createValidStructElem() throws Exception {
        COSDictionary node = new COSDictionary();
        node.setName(COSName.TYPE, "StructElem");
        PDStructureNode result = PDStructureNode.create(node);
        Assertions.assertTrue(result instanceof PDStructureElement);
    }

    @Test
    public void createInvalidType() throws Exception {
        COSDictionary node = new COSDictionary();
        node.setName(COSName.TYPE, "InvalidType");
        Assertions.assertThrows(IllegalArgumentException.class, () -> PDStructureNode.create(node));
    }
}