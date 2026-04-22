package org.apache.pdfbox.pdmodel.common;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDNameTreeNode_getKids_Test {

    private PDNameTreeNode<COSDictionary> node = new PDNameTreeNode<>();

    @Test
    public void testGetKidsReturnsNonNullListWhenKidsExist() throws Exception {
        COSArray kids = new COSArray();
        COSDictionary childDict1 = new COSDictionary();
        COSDictionary childDict2 = new COSDictionary();
        kids.add(childDict1);
        kids.add(childDict2);
        node.setItem(COSName.KIDS, kids);
        
        List<PDNameTreeNode<COSDictionary>> result = node.getKids();
        
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
    }

    @Test
    public void testGetKidsReturnsNullWhenNoKidsExist() throws Exception {
        node.setItem(COSName.KIDS, (COSArray) null);
        
        List<PDNameTreeNode<COSDictionary>> result = node.getKids();
        
        Assertions.assertNull(result);
    }

    @Test
    public void testGetKidsHandlesEmptyKidsArray() throws Exception {
        COSArray kids = new COSArray();
        node.setItem(COSName.KIDS, kids);
        
        List<PDNameTreeNode<COSDictionary>> result = node.getKids();
        
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }
}