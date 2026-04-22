package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDDocumentNameDictionary_setDests_Test {

    @Test
    void setDestsThrowsNullPointerExceptionWhenCatalogIsNull() throws Exception {
        // Setup:
        PDDocumentNameDictionary instance = new PDDocumentNameDictionary(null);
        org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDDestinationNameTreeNode dests = new org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDDestinationNameTreeNode();

        // Method calls:
        // The method call is wrapped in a lambda for assertThrows
        
        // Assertions:
        assertThrows(NullPointerException.class, () -> instance.setDests(dests));
    }
}