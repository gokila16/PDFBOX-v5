package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPage_setBleedBox_Test {

    @Test
    public void setBleedBox_validRectangle() throws Exception {
        PDRectangle bleedBox = new PDRectangle(10, 10, 100, 100);
        PDPage page = new PDPage(); // Corrected to use PDPage instead of Page
        page.setBleedBox(bleedBox);
        Assertions.assertNotNull(page.getBleedBox()); // Assuming getBleedBox() retrieves the set BleedBox
    }

    @Test
    public void setBleedBox_nullInput() throws Exception {
        PDPage page = new PDPage(); // Corrected to use PDPage instead of Page
        page.setBleedBox((PDRectangle) null);
        Assertions.assertThrows(NullPointerException.class, () -> page.getBleedBox()); // Assuming getBleedBox() should throw an exception if BleedBox is not set
    }

    @Test
    public void setBleedBox_emptyRectangle() throws Exception {
        PDRectangle bleedBox = new PDRectangle(0, 0, 0, 0);
        PDPage page = new PDPage(); // Corrected to use PDPage instead of Page
        page.setBleedBox(bleedBox);
        PDRectangle retrievedBleedBox = page.getBleedBox(); // Store the result in a variable
        Assertions.assertNotNull(retrievedBleedBox); // Ensure retrievedBleedBox is not null
    }
}