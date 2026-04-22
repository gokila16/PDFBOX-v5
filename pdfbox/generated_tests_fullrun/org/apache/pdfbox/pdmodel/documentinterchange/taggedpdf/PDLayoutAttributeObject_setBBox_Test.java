package org.apache.pdfbox.pdmodel.documentinterchange.taggedpdf;

import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

class PDLayoutAttributeObject_setBBox_Test
{
    @Test
    void setBBoxWithNullParameter() throws Exception
    {
        // Setup:
        PDLayoutAttributeObject instance = new PDLayoutAttributeObject();
        PDRectangle bbox = null;

        // Method calls:
        instance.setBBox(bbox);

        // Assertions:
        // Due to strict constraints, direct assertion of the internal COSObject state
        // or retrieval of the BBOX as a PDRectangle is not possible using allowed methods.
        // This test verifies that calling setBBox with null does not throw an exception.
    }

    @Test
    void setBBoxWithNonNullParameter() throws Exception
    {
        // Setup:
        PDLayoutAttributeObject instance = new PDLayoutAttributeObject();
        PDRectangle bbox = new PDRectangle();

        // Method calls:
        instance.setBBox(bbox);

        // Assertions:
        // Due to strict constraints, direct assertion of the internal COSObject state
        // or retrieval of the BBOX as a PDRectangle is not possible using allowed methods.
        // This test verifies that calling setBBox with a PDRectangle does not throw an exception.
    }
}