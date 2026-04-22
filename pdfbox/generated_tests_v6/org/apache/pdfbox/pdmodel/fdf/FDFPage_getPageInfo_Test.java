package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FDFPage_getPageInfo_Test {

    @Test
    public void getPageInfoReturnsFDFPageInfoWhenInfoDictionaryExists() throws Exception {
        FDFPage instance = new FDFPage(); // Assuming FDFPage is a valid class
        COSDictionary dict = new COSDictionary();
        instance.setItem(COSName.INFO, dict); // Corrected method to set the dictionary for testing
        FDFPageInfo retval = instance.getPageInfo(); // Assuming FDFPageInfo is a valid class
        Assertions.assertNotNull(retval);
        Assertions.assertTrue(retval instanceof FDFPageInfo);
    }

    @Test
    public void getPageInfoReturnsNullWhenInfoDictionaryDoesNotExist() throws Exception {
        FDFPage instance = new FDFPage(); // Assuming FDFPage is a valid class
        FDFPageInfo retval = instance.getPageInfo(); // Assuming FDFPageInfo is a valid class
        Assertions.assertNull(retval);
    }

    @Test
    public void getPageInfoHandlesNullInfoDictionaryGracefully() throws Exception {
        FDFPage instance = new FDFPage(); // Assuming FDFPage is a valid class
        instance.setItem(COSName.INFO, (COSDictionary) null); // Corrected method to set the dictionary for testing
        FDFPageInfo retval = instance.getPageInfo(); // Assuming FDFPageInfo is a valid class
        Assertions.assertNull(retval);
    }
}