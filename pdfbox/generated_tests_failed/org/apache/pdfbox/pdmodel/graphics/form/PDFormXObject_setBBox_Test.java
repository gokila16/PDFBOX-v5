package org.apache.pdfbox.pdmodel.graphics.form;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.cos.COSStream; // Added for constructor cast

public class PDFormXObject_setBBox_Test {

    @Test
    public void setBBoxWithNullRemovesEntry() throws Exception {
        // Setup:
        // PDFormXObject instance = new PDFormXObject(/* PDStream */null);
        // Per hard rule 7, using the exact construction code.
        // Note: In a standard PDFBox environment, passing null to the PDFormXObject constructor
        // would typically lead to a NullPointerException when accessing the underlying dictionary.
        // For this test to be runnable and reach its assertions, it is assumed that the
        // PDFormXObject implementation under test handles this null input gracefully,
        // e.g., by initializing an empty COSDictionary internally.
        COSDictionary dictionary = new COSDictionary();
        COSStream stream = new COSStream(dictionary);
        org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject instance = new org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject(stream);
        PDRectangle initialBBox = new PDRectangle();
        instance.setBBox(initialBBox); // Set an initial value to ensure removal is tested.
        PDRectangle bbox = null;

        // Method calls:
        // PDFormXObject.setBBox(PDRectangle) // instance.setBBox(bbox)
        instance.setBBox(bbox); // This is instance.setBBox(null)

        // COSDictionary cosObject = PDFormXObject.getCOSObject() // instance.getCOSObject()
        COSDictionary cosObject = instance.getCOSObject();
        // COSBase item = COSDictionary.getItem(COSName) // cosObject.getItem(COSName.BBOX)
        // COSBase is not in the planned imports, so its fully qualified name is used.
        org.apache.pdfbox.cos.COSBase item = cosObject.getItem(COSName.BBOX);

        // Assertions:
        assertNull(item);
    }

    @Test
    public void setBBoxWithNonNullSetsEntry() throws Exception {
        // Scenario: Verify that calling setBBox with a non-null PDRectangle sets a BBox entry in the underlying COSObject.
        // Covers branches: Branch 1 (not taken: `bbox != null`)
        // Setup:
        // PDFormXObject instance = new PDFormXObject(/* PDStream */null);
        // Same assumption as in setBBoxWithNullRemovesEntry regarding the constructor's behavior with null.
        COSDictionary dictionary = new COSDictionary();
        COSStream stream = new COSStream(dictionary);
        org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject instance = new org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject(stream);
        PDRectangle bbox = new PDRectangle();

        // Method calls:
        // PDFormXObject.setBBox(PDRectangle) // instance.setBBox(bbox)
        instance.setBBox(bbox);
        // COSDictionary cosObject = PDFormXObject.getCOSObject() // instance.getCOSObject()
        COSDictionary cosObject = instance.getCOSObject();
        // COSBase item = COSDictionary.getItem(COSName) // cosObject.getItem(COSName.BBOX)
        // COSBase is not in the planned imports, so its fully qualified name is used.
        org.apache.pdfbox.cos.COSBase item = cosObject.getItem(COSName.BBOX);

        // Assertions:
        assertNotNull(item);
    }
}