package org.apache.pdfbox.pdmodel.graphics.form;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;

public class PDFormXObject_getResources_Test {

    @Test
    public void getResources_withExistingResourcesDictionary() throws Exception {
        // Setup:
        COSDictionary resourcesDict = new COSDictionary();
        COSStream cosStream = new COSStream();
        cosStream.setItem(COSName.RESOURCES, resourcesDict);
        PDStream pdStream = new PDStream(cosStream);
        PDFormXObject instance = new PDFormXObject(pdStream);

        // Method calls:
        PDResources result = instance.getResources();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDResources.class, result);
    }

    @Test
    public void getResources_withResourcesKeyButNotDictionary() throws Exception {
        // Setup:
        COSStream cosStream = new COSStream();
        cosStream.setItem(COSName.RESOURCES, COSName.NULL); // Value is not a COSDictionary
        PDStream pdStream = new PDStream(cosStream);
        PDFormXObject instance = new PDFormXObject(pdStream);

        // Method calls:
        PDResources result = instance.getResources();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDResources.class, result);
        // Cannot assert that it's an "empty" PDResources without accessing internal state,
        // but the constructor new PDResources() creates an empty one.
    }

    @Test
    public void getResources_withoutResourcesKey() throws Exception {
        // Setup:
        COSStream cosStream = new COSStream(); // An empty COSStream, no RESOURCES key
        PDStream pdStream = new PDStream(cosStream);
        PDFormXObject instance = new PDFormXObject(pdStream);

        // Method calls:
        PDResources result = instance.getResources();

        // Assertions:
        Assertions.assertNull(result);
    }
}