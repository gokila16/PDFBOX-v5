package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.cos.COSDocument;

public class PDPage_setResources_Test
{
    @Test
    public void setResourcesWithNonNullResources() throws Exception
    {
        // Setup:
        COSDocument cosDocument = new COSDocument();
        PDPage pdPage = new PDPage(new COSDictionary());
        PDResources pdResources = new PDResources();

        // Method calls:
        pdPage.setResources(pdResources);

        // Assertions:
        Assertions.assertEquals(pdResources, pdPage.getResources());
        // Replaced the hallucinated method call PDResources.getCOSObject
        // Verify that the underlying COSDictionary contains the resources and they are of the expected type.
        Assertions.assertTrue(pdPage.getCOSObject().containsKey(COSName.RESOURCES));
        Assertions.assertTrue(pdPage.getCOSObject().getItem(COSName.RESOURCES) instanceof COSDictionary);
    }

    @Test
    public void setResourcesWithNullResources() throws Exception
    {
        // Setup:
        COSDocument cosDocument = new COSDocument();
        PDPage pdPage = new PDPage(new COSDictionary());
        // Optionally set initial resources to ensure removeItem works
        PDResources initialResources = new PDResources();
        pdPage.setResources(initialResources); // Call to set initial resources

        // Method calls:
        pdPage.setResources((PDResources) null);

        // Assertions:
        Assertions.assertNull(pdPage.getResources());
        Assertions.assertFalse(pdPage.getCOSObject().containsKey(COSName.RESOURCES));
    }
}