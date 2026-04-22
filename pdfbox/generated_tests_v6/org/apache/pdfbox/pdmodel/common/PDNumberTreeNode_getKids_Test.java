package org.apache.pdfbox.pdmodel.common;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDNumberTreeNode_getKids_Test {

    @Test
    public void getKidsReturnsChildrenWhenKidsExist() throws Exception {
        COSArray kids = new COSArray();
        COSDictionary child1 = new COSDictionary();
        COSDictionary child2 = new COSDictionary();
        kids.add((COSBase) child1);
        kids.add((COSBase) child2);
        COSDictionary node = new COSDictionary();
        node.setItem(COSName.KIDS, kids);
        PDNumberTreeNode pdNumberTreeNode = new PDNumberTreeNode(node);
        List<PDNumberTreeNode> result = pdNumberTreeNode.getKids();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
    }

    @Test
    public void getKidsReturnsNullWhenNoKidsExist() throws Exception {
        COSDictionary node = new COSDictionary();
        PDNumberTreeNode pdNumberTreeNode = new PDNumberTreeNode(node);
        List<PDNumberTreeNode> result = pdNumberTreeNode.getKids();
        Assertions.assertNull(result);
    }

    @Test
    public void getKidsThrowsNullPointerExceptionWhenNodeIsNull() throws Exception {
        PDNumberTreeNode pdNumberTreeNode = new PDNumberTreeNode((COSDictionary) null);
        Assertions.assertThrows(NullPointerException.class, () -> pdNumberTreeNode.getKids());
    }
}