package org.apache.pdfbox.pdmodel.common;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;

public class PDNameTreeNode_setKids_Test {

    private PDNameTreeNode<Object> node = new PDNameTreeNode<Object>() {
        // Provide an anonymous implementation of the abstract class
    };

    @Test
    public void setKids_happyPath() throws IOException {
        List<PDNameTreeNode<Object>> kids = new ArrayList<>();
        PDNameTreeNode<Object> kidsNode1 = new PDNameTreeNode<Object>() {
            // Provide an anonymous implementation of the abstract class
        };
        PDNameTreeNode<Object> kidsNode2 = new PDNameTreeNode<Object>() {
            // Provide an anonymous implementation of the abstract class
        };
        kids.add(kidsNode1);
        kids.add(kidsNode2);
        kidsNode1.setParent(this.node);
        kidsNode2.setParent(this.node);
        node.setItem(COSName.KIDS, new COSArray(kids));
        COSArray expectedKidsArray = new COSArray();
        for (PDNameTreeNode<Object> kid : kids) {
            expectedKidsArray.add(kid);
        }
        Assertions.assertEquals(expectedKidsArray, node.getObject(COSName.KIDS));
    }

    @Test
    public void setKids_emptyList() throws IOException {
        List<PDNameTreeNode<Object>> kids = Collections.emptyList();
        node.setItem(COSName.KIDS, null);
        node.setItem(COSName.LIMITS, null);
        Assertions.assertNull(node.getObject(COSName.KIDS));
    }

    @Test
    public void setKids_nullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> node.setKids(null));
    }
}