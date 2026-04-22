package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDStructureNode_create_Test {

    @Test
    void createReturnsPDStructureTreeRootWhenTypeIsStructTreeRoot() throws Exception {
        // Setup:
        COSDictionary node = new COSDictionary();
        node.setName(COSName.TYPE, "StructTreeRoot");
        // Method calls:
        org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureNode result = org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureNode.create(node);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureTreeRoot.class, result);
    }

    @Test
    void createReturnsPDStructureElementWhenTypeIsNull() throws Exception {
        // Setup:
        COSDictionary node = new COSDictionary();
        // Type entry is intentionally not set, so getNameAsString(COSName.TYPE) returns null
        // Method calls:
        org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureNode result = org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureNode.create(node);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureElement.class, result);
    }

    @Test
    void createReturnsPDStructureElementWhenTypeIsStructElem() throws Exception {
        // Setup:
        COSDictionary node = new COSDictionary();
        node.setName(COSName.TYPE, "StructElem");
        // Method calls:
        org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureNode result = org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureNode.create(node);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureElement.class, result);
    }

    @Test
    void createThrowsIllegalArgumentExceptionWhenTypeIsUnknown() throws Exception {
        // Setup:
        COSDictionary node = new COSDictionary();
        node.setName(COSName.TYPE, "UnknownType");
        // Method calls:
        // No direct method call, wrapped in lambda for assertThrows
        // Assertions:
        Assertions.assertThrows(java.lang.IllegalArgumentException
.class, () -> org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureNode.create(node));
    }
}