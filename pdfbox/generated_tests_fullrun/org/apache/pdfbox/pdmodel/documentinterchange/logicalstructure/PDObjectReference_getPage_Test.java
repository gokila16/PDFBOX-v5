package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;

public class PDObjectReference_getPage_Test {

    @Test
    void getPageReturnsPageWhenPageEntryExists() throws Exception {
        // Setup:
        // Assumption: PDObjectReference has a default constructor as per the plan's setup.
        PDObjectReference instance = new PDObjectReference();
        COSDictionary pageEntryDict = new COSDictionary();
        // Fix: PDObjectReference does not have a direct setItem method for COSDictionary.
        // It wraps a COSDictionary, so we need to get that dictionary first and then set the item on it.
        COSDictionary cosObject = instance.getCOSObject();
        cosObject.setItem(COSName.PG, pageEntryDict);

        // Method calls:
        PDPage resultPage = instance.getPage();

        // Assertions:
        Assertions.assertNotNull(resultPage);
    }

    @Test
    void getPageReturnsNullWhenPageEntryDoesNotExist() throws Exception {
        // Setup:
        // Assumption: PDObjectReference has a default constructor as per the plan's setup.
        PDObjectReference instance = new PDObjectReference();

        // Method calls:
        PDPage resultPage = instance.getPage();

        // Assertions:
        Assertions.assertNull(resultPage);
    }
}