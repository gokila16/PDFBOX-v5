package org.apache.pdfbox.pdmodel.documentinterchange.markedcontent;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentMembershipDictionary;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PDPropertyList_create_Test {

    @Test
    public void createReturnsPDOptionalContentGroupWhenTypeIsOCG() throws Exception {
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.TYPE, COSName.OCG);
        COSObjectable result = PDPropertyList.create(dict);
        assertNotNull(result);
    }

    @Test
    public void createReturnsPDOptionalContentMembershipDictionaryWhenTypeIsOCMD() throws Exception {
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.TYPE, COSName.OCMD);
        COSObjectable result = PDPropertyList.create(dict);
        assertNotNull(result);
    }

    @Test
    public void createReturnsPDPropertyListForUnknownType() throws Exception {
        COSDictionary dict = new COSDictionary();
        COSName unknownType = new COSName("UNKNOWN_TYPE"); // Corrected line
        dict.setItem(COSName.TYPE, unknownType);
        COSObjectable result = PDPropertyList.create(dict);
        assertNotNull(result);
    }
}