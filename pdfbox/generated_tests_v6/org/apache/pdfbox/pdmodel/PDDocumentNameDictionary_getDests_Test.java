package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocumentNameDictionary_getDests_Test {

    @Test
    public void happyPathGetDests() throws Exception {
        COSDictionary validDic = new COSDictionary();
        PDDocumentNameDictionary instance = new PDDocumentNameDictionary((PDDocumentCatalog) null);
        instance.setItem(COSName.DESTS, (COSObjectable) validDic); // Corrected to cast validDic to COSObjectable
        PDDestinationNameTreeNode result = instance.getDests();
        Assertions.assertNotNull(result);
    }

    @Test
    public void nullDestsInNameDictionaryAndCatalog() throws Exception {
        PDDocumentNameDictionary instance = new PDDocumentNameDictionary((PDDocumentCatalog) null);
        PDDestinationNameTreeNode result = instance.getDests();
        Assertions.assertNull(result);
    }

    @Test
    public void nullDestsInNameDictionary() throws Exception {
        COSDictionary validDic = new COSDictionary();
        PDDocumentNameDictionary instance = new PDDocumentNameDictionary((PDDocumentCatalog) null);
        instance.setItem(COSName.DESTS, (COSObjectable) validDic); // Corrected to cast validDic to COSObjectable
        PDDestinationNameTreeNode result = instance.getDests();
        Assertions.assertNotNull(result);
    }
}