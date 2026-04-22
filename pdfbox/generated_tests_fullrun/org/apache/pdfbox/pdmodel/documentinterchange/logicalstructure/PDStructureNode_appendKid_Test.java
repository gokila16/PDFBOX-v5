package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import java.lang.NullPointerException;

public class PDStructureNode_appendKid_Test {

    @Test
    public void appendKid_nullStructureElement_throwsNullPointerException() {
        PDStructureNode instance = new PDStructureElement("Div", null);
        PDStructureElement structureElement = null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.appendKid(structureElement));
    }

    @Test
    public void appendKid_validStructureElement_noException() throws Exception {
        PDStructureNode instance = new PDStructureElement("Div", null);
        // The original test initialized PDStructureElement with a null COSDictionary,
        // which caused a NullPointerException when its getCOSObject() method was called
        // internally by setParent. A COSDictionary must be provided.
        PDStructureElement structureElement = new PDStructureElement(new COSDictionary());
        instance.appendKid(structureElement);
        // No exception is thrown, which is the assertion for this test.
    }
}