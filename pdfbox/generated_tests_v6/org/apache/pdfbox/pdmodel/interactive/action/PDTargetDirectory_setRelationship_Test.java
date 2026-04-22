package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;

public class PDTargetDirectory_setRelationship_Test {

    @Test
    public void testSetRelationshipWithParent() throws Exception {
        PDTargetDirectory instance = new PDTargetDirectory();
        COSName relationship = COSName.P;
        Assertions.assertDoesNotThrow(() -> instance.setRelationship(relationship));
    }

    @Test
    public void testSetRelationshipWithChild() throws Exception {
        PDTargetDirectory instance = new PDTargetDirectory();
        COSName relationship = COSName.C;
        Assertions.assertDoesNotThrow(() -> instance.setRelationship(relationship));
    }

    @Test
    public void testSetRelationshipWithInvalidValue() throws Exception {
        PDTargetDirectory instance = new PDTargetDirectory();
        COSName relationship = new COSName("invalid"); // This line needs to be corrected
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setRelationship(relationship));
    }
}