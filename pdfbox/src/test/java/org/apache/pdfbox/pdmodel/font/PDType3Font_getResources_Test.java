package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.font.PDType3Font;

public class PDType3Font_getResources_Test {

    @Test
    public void getResources_initialCall_returnsNewPDResourcesWhenResourcesExist() throws Exception {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        COSDictionary resDict = new COSDictionary();
        fontDict.setItem(COSName.RESOURCES, resDict);
        PDType3Font instance = new PDType3Font(fontDict);

        // Method calls:
        PDResources result = instance.getResources();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof PDResources);
    }

    @Test
    public void getResources_initialCall_returnsNullWhenNoResourcesExist() throws Exception {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        PDType3Font instance = new PDType3Font(fontDict);

        // Method calls:
        PDResources result = instance.getResources();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getResources_subsequentCall_returnsCachedPDResources() throws Exception {
        // Setup:
        COSDictionary fontDict = new COSDictionary();
        COSDictionary resDict = new COSDictionary();
        fontDict.setItem(COSName.RESOURCES, resDict);
        PDType3Font instance = new PDType3Font(fontDict);
        PDResources firstResult = instance.getResources();

        // Method calls:
        PDResources secondResult = instance.getResources();

        // Assertions:
        Assertions.assertNotNull(firstResult);
        Assertions.assertSame(firstResult, secondResult);
    }

    @Test
    public void getResources_withNullInternalDictionary_throwsNullPointerException() {
        // Setup:
        PDType3Font instance = new PDType3Font((COSDictionary) null);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.getResources());
    }
}