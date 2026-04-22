package org.apache.pdfbox.pdmodel.common;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDNumberTreeNode_setKids_Test {

    private PDNumberTreeNode instance = new PDNumberTreeNode(new COSDictionary(), PDNumberTreeNode.class); // Corrected constructor

    @Test
    public void setKids_happyPath() throws Exception {
        List<PDNumberTreeNode> kids = new ArrayList<>();
        PDNumberTreeNode firstKid = new PDNumberTreeNode(new COSDictionary(), PDNumberTreeNode.class); // Corrected constructor
        PDNumberTreeNode lastKid = new PDNumberTreeNode(new COSDictionary(), PDNumberTreeNode.class); // Corrected constructor
        firstKid.setLowerLimit(1); // Assuming this method is accessible
        lastKid.setUpperLimit(10); // Assuming this method is accessible
        kids.add(firstKid);
        kids.add(lastKid);
        instance.setKids(kids);
        Assertions.assertEquals(1, instance.getLowerLimit());
        Assertions.assertEquals(10, instance.getUpperLimit());
        Assertions.assertNotNull(instance.getKids());
    }

    @Test
    public void setKids_emptyList() throws Exception {
        List<PDNumberTreeNode> kids = new ArrayList<>();
        instance.setKids(kids);
        Assertions.assertNull(instance.getLowerLimit());
        Assertions.assertNull(instance.getUpperLimit());
        Assertions.assertNull(instance.getKids());
    }

    @Test
    public void setKids_nullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> instance.setKids(null));
    }
}