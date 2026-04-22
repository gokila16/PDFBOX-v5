package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDNumberTreeNode_setKids_Test {

    private PDNumberTreeNode pdNumberTreeNode;
    private COSDictionary node;

    @BeforeEach
    void setUp() {
        node = new COSDictionary(); // Ensure COSDictionary is imported
        pdNumberTreeNode = new PDNumberTreeNode(node);
    }

    @Test
    void testSetKids_withValidKids_updatesLimitsAndKids() {
        // Arrange
        PDNumberTreeNode firstKid = Mockito.mock(PDNumberTreeNode.class);
        PDNumberTreeNode lastKid = Mockito.mock(PDNumberTreeNode.class);
        List<PDNumberTreeNode> kids = Arrays.asList(firstKid, lastKid);

        Mockito.when(firstKid.getLowerLimit()).thenReturn(1);
        Mockito.when(lastKid.getUpperLimit()).thenReturn(10);

        // Act
        pdNumberTreeNode.setKids(kids);

        // Assert
        assertEquals(1, pdNumberTreeNode.getLowerLimit());
        assertEquals(10, pdNumberTreeNode.getUpperLimit());
        assertEquals(new COSArray(kids), node.getDictionaryObject(COSName.KIDS)); // Ensure COSArray and COSName are imported
    }

    @Test
    void testSetKids_withEmptyKids_removesLimitsAndKids() {
        // Arrange
        List<PDNumberTreeNode> kids = Arrays.asList();

        // Act
        pdNumberTreeNode.setKids(kids);

        // Assert
        assertNull(node.getDictionaryObject(COSName.KIDS));
        assertNull(node.getDictionaryObject(COSName.LIMITS));
    }

    @Test
    void testSetKids_withNullKids_removesLimitsAndKids() {
        // Act
        pdNumberTreeNode.setKids(null);

        // Assert
        assertNull(node.getDictionaryObject(COSName.KIDS));
        assertNull(node.getDictionaryObject(COSName.LIMITS));
    }
}