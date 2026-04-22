package org.apache.pdfbox.pdmodel.graphics.form;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;

public class PDFormXObject_getResources_Test
{
    @Test
    public void getResources_withExistingResourcesDictionary() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDStream pdStream = new PDStream(document);
        PDFormXObject instance = new PDFormXObject(pdStream);
        COSDictionary cosObject = pdStream.getCOSObject();
        COSDictionary resourcesDict = new COSDictionary();
        cosObject.setItem(COSName.RESOURCES, resourcesDict);
        // ResourceCache is abstract; cannot be instantiated directly.
        // The PDFormXObject instance already gets its ResourceCache from the PDStream/PDDocument.

        // Method calls:
        PDResources result = instance.getResources();

        // Assertions:
        assertNotNull(result);
    }

    @Test
    public void getResources_withNonDictionaryResourceEntry() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDStream pdStream = new PDStream(document);
        PDFormXObject instance = new PDFormXObject(pdStream);
        COSDictionary cosObject = pdStream.getCOSObject();
        cosObject.setItem(COSName.RESOURCES, COSName.A); // A COSName is not a COSDictionary
        // ResourceCache is abstract; cannot be instantiated directly.
        // The PDFormXObject instance already gets its ResourceCache from the PDStream/PDDocument.

        // Method calls:
        PDResources result = instance.getResources();

        // Assertions:
        assertNotNull(result);
    }

    @Test
    public void getResources_withoutResourcesEntry() throws Exception
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDStream pdStream = new PDStream(document);
        PDFormXObject instance = new PDFormXObject(pdStream);
        COSDictionary cosObject = pdStream.getCOSObject();
        // No item set for COSName.RESOURCES
        // ResourceCache is abstract; cannot be instantiated directly.
        // The PDFormXObject instance already gets its ResourceCache from the PDStream/PDDocument.

        // Method calls:
        PDResources result = instance.getResources();

        // Assertions:
        assertNull(result);
    }
}