package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable; // Added import for COSObjectable

public class FDFPage_getPageInfo_Test {

    @Test
    public void getPageInfoReturnsNullWhenInfoDictionaryIsNull() throws Exception {
        // Setup:
        COSDictionary internalPageDict = new COSDictionary();
        // internalPageDict does not have COSName.INFO set, so getDictionaryObject(COSName.INFO) will return null.
        FDFPage instance = new FDFPage(internalPageDict); // Assumed constructor

        // Method calls:
        FDFPageInfo result = instance.getPageInfo();

        // Assertions:
        assertNull(result);
    }

    @Test
    public void getPageInfoReturnsFDFPageInfoWhenInfoDictionaryIsPresent() throws Exception {
        // Setup:
        COSDictionary internalPageDict = new COSDictionary();
        COSDictionary infoDict = new COSDictionary();
        internalPageDict.setItem(COSName.INFO, infoDict);
        FDFPage instance = new FDFPage(internalPageDict); // Assumed constructor

        // Method calls:
        FDFPageInfo result = instance.getPageInfo();

        // Assertions:
        assertNotNull(result);
        // The FDFPageInfo class typically wraps a COSDictionary and implements COSObjectable.
        // Therefore, to get the underlying COSDictionary, getCOSObject() is used.
        assertEquals(infoDict, ((COSObjectable) result).getCOSObject());
    }
}