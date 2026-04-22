package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureNode;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureElement;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureTreeRoot;
import java.lang.IllegalArgumentException;

public class PDStructureNode_create_Test
{
    @Test
    void createStructTreeRootType() throws Exception
    {
        // Setup:
        COSDictionary node = new COSDictionary();
        node.setName(COSName.TYPE, "StructTreeRoot");

        // Method calls:
        PDStructureNode result = PDStructureNode.create(node);

        // Assertions:
        Assertions.assertInstanceOf(PDStructureTreeRoot.class, result);
    }

    @Test
    void createStructElementWhenTypeIsNull() throws Exception
    {
        // Setup:
        COSDictionary node = new COSDictionary();

        // Method calls:
        PDStructureNode result = PDStructureNode.create(node);

        // Assertions:
        Assertions.assertInstanceOf(PDStructureElement.class, result);
    }

    @Test
    void createStructElementWhenTypeIsStructElem() throws Exception
    {
        // Setup:
        COSDictionary node = new COSDictionary();
        node.setName(COSName.TYPE, "StructElem");

        // Method calls:
        PDStructureNode result = PDStructureNode.create(node);

        // Assertions:
        Assertions.assertInstanceOf(PDStructureElement.class, result);
    }

    @Test
    void throwsExceptionForInvalidType()
    {
        // Setup:
        COSDictionary node = new COSDictionary();
        node.setName(COSName.TYPE, "InvalidType");

        // Method calls:
        IllegalArgumentException thrown = Assertions.assertThrows(IllegalArgumentException.class, () -> PDStructureNode.create(node));

        // Assertions:
        Assertions.assertEquals("Dictionary must not include a Type entry with a value that is neither StructTreeRoot nor StructElem.", thrown.getMessage());
    }
}