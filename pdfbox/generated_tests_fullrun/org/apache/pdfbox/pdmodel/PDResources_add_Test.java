package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;
import org.apache.pdfbox.pdmodel.PDResources;

public class PDResources_add_Test {

    @Test
    void addPDOptionalContentGroupReturnsNewNameAndExistingNameOnSecondAdd() throws Exception {
        PDResources instance = new PDResources();
        // The PDOptionalContentGroup constructor requires an argument (either a String or a COSDictionary).
        // Providing a String name for the OCG.
        PDOptionalContentGroup ocg = new PDOptionalContentGroup("Test OCG");

        COSName firstName = instance.add(ocg);
        COSName secondName = instance.add(ocg);

        assertNotNull(firstName);
        assertSame(firstName, secondName);
    }

    @Test
    void addPDPropertyListReturnsNewNameAndExistingNameOnSecondAdd() throws Exception {
        PDResources instance = new PDResources();
        COSDictionary dict = new COSDictionary();
        PDPropertyList properties = PDPropertyList.create(dict);

        COSName firstName = instance.add(properties);
        COSName secondName = instance.add(properties);

        assertNotNull(firstName);
        assertSame(firstName, secondName);
    }
}