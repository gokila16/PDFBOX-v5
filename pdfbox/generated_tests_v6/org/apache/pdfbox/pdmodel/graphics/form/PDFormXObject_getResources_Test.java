package org.apache.pdfbox.pdmodel.graphics.form;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFormXObject_getResources_Test {

    @Test
    public void testGetResourcesReturnsPDResourcesWhenResourcesExist() throws IOException {
        PDStream stream = new PDStream((PDDocument) null); // Create a valid PDStream instance
        PDFormXObject instance = new PDFormXObject(stream);
        COSDictionary resources = new COSDictionary();
        instance.getCOSObject().setItem(COSName.RESOURCES, resources);
        PDResources result = instance.getResources();
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof PDResources);
    }

    @Test
    public void testGetResourcesReturnsEmptyPDResourcesWhenResourcesKeyExistsButIsEmpty() throws IOException {
        PDStream stream = new PDStream((PDDocument) null); // Create a valid PDStream instance
        PDFormXObject instance = new PDFormXObject(stream);
        COSDictionary resources = new COSDictionary();
        instance.getCOSObject().setItem(COSName.RESOURCES, resources);
        instance.getCOSObject().setItem(COSName.RESOURCES, new COSDictionary()); // Empty resources
        PDResources result = instance.getResources();
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof PDResources);
    }

    @Test
    public void testGetResourcesReturnsNullWhenNoResourcesAvailable() throws IOException {
        PDStream stream = new PDStream((PDDocument) null); // Create a valid PDStream instance
        PDFormXObject instance = new PDFormXObject(stream);
        instance.getCOSObject().clear(); // No resources set
        PDResources result = instance.getResources();
        Assertions.assertNull(result);
    }
}