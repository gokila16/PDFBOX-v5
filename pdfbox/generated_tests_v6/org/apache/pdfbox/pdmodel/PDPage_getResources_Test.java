package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.PDResources;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPage_getResources_Test {

    @Test
    public void happyPathGetResources() throws IOException {
        COSDictionary resourcesDict = new COSDictionary();
        PDResources expectedResources = new PDResources(resourcesDict);
        PDPage page = new PDPage();
        resourcesDict.setItem(COSName.RESOURCES, resourcesDict);
        
        PDResources resources = page.getResources();
        
        Assertions.assertNotNull(resources);
        Assertions.assertEquals(expectedResources, resources);
    }

    @Test
    public void nullResources() throws Exception {
        PDPage page = new PDPage();
        
        Assertions.assertThrows(NullPointerException.class, () -> page.getResources());
    }

    @Test
    public void edgeCaseResources() throws IOException {
        COSDictionary resourcesDict = new COSDictionary();
        PDPage page = new PDPage();
        resourcesDict.setItem(COSName.RESOURCES, resourcesDict);
        
        PDResources resources = page.getResources();
        
        Assertions.assertNotNull(resources);
        Assertions.assertTrue(resources instanceof PDResources);
    }
}