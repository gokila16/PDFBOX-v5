package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDResources_add_Test {

    @Test
    public void addPropertyListHappyPath() throws IOException {
        PDResources instance = new PDResources();
        PDPropertyList properties = PDPropertyList.create(new COSDictionary());
        COSName patternName = instance.add(properties);
        Assertions.assertEquals(COSName.PROPERTIES, patternName);
    }

    @Test
    public void addOptionalContentGroup() throws IOException {
        PDResources instance = new PDResources();
        PDOptionalContentGroup properties = new PDOptionalContentGroup(COSName.OCG.getName()); // Corrected constructor usage
        COSName patternName = instance.add(properties);
        Assertions.assertEquals(COSName.PROPERTIES, patternName);
    }

    @Test
    public void addNullPropertyList() throws Exception {
        PDResources instance = new PDResources();
        Assertions.assertThrows(NullPointerException.class, () -> instance.add(null));
    }
}