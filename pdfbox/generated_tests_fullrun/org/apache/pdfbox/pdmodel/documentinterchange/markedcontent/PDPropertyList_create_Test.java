package org.apache.pdfbox.pdmodel.documentinterchange.markedcontent;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentMembershipDictionary;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class PDPropertyList_create_Test
{
    @Test
    void createReturnsPDOptionalContentGroupWhenTypeIsOCG() throws Exception
    {
        COSDictionary dict = new COSDictionary();
        COSName typeKey = COSName.TYPE;
        COSName ocgValue = COSName.OCG;
        dict.setItem(typeKey, ocgValue);

        PDPropertyList result = PDPropertyList.create(dict);

        assertInstanceOf(PDOptionalContentGroup.class, result);
    }

    @Test
    void createReturnsPDOptionalContentMembershipDictionaryWhenTypeIsOCMD() throws Exception
    {
        COSDictionary dict = new COSDictionary();
        COSName typeKey = COSName.TYPE;
        COSName ocmdValue = COSName.OCMD;
        dict.setItem(typeKey, ocmdValue);

        PDPropertyList result = PDPropertyList.create(dict);

        assertInstanceOf(PDOptionalContentMembershipDictionary.class, result);
    }

    @Test
    void createReturnsPDPropertyListWhenTypeEntryIsMissing() throws Exception
    {
        COSDictionary dict = new COSDictionary();

        PDPropertyList result = PDPropertyList.create(dict);

        assertInstanceOf(PDPropertyList.class, result);
    }
}