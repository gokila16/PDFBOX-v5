package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDObjectReference_getPage_Test {

    @Test
    void getPageReturnsPDPageWhenPageDictIsNotNull() throws Exception {
        COSDictionary pageDict = new COSDictionary();
        PDObjectReference instance = new PDObjectReference();
        instance.getCOSObject().setItem(COSName.PG, pageDict);
        PDPage result = instance.getPage();
        Assertions.assertNotNull(result);
    }

    @Test
    void getPageReturnsNullWhenPageDictIsNull() throws Exception {
        PDObjectReference instance = new PDObjectReference();
        PDPage result = instance.getPage();
        Assertions.assertNull(result);
    }

    @Test
    void getPageThrowsNullPointerExceptionWhenCOSObjectIsNull() throws Exception {
        PDObjectReference instance = new PDObjectReference() {
            @Override
            public COSDictionary getCOSObject() {
                return null; // Override to return null for testing
            }
        };
        Assertions.assertThrows(NullPointerException.class, () -> instance.getPage());
    }
}