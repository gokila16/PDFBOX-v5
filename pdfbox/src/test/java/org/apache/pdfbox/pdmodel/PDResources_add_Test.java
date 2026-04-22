package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;

public class PDResources_add_Test
{
    @Test
    void add_PDOptionalContentGroup_returnsCOSName() throws Exception
    {
        PDResources instance = new PDResources();
        COSDictionary dictionary = new COSDictionary();
        // The PDOptionalContentGroup constructor expects the dictionary to contain at least /Type /OCG.
        // Without this, getDictionaryObject(COSName.TYPE) returns null, leading to a NullPointerException
        // when Object.equals() is called on the null return value.
        dictionary.setItem(COSName.TYPE, COSName.OCG);
        PDOptionalContentGroup ocg = new PDOptionalContentGroup(dictionary);
        COSName result = instance.add(ocg);
        Assertions.assertNotNull(result);
    }

    @Test
    void add_PDPropertyList_returnsCOSName() throws Exception
    {
        PDResources instance = new PDResources();
        COSDictionary dictionary = new COSDictionary();
        PDPropertyList propertyList = PDPropertyList.create(dictionary);
        COSName result = instance.add(propertyList);
        Assertions.assertNotNull(result);
    }

    @Test
    void add_samePDOptionalContentGroupTwice_returnsSameCOSName() throws Exception
    {
        PDResources instance = new PDResources();
        COSDictionary dictionary = new COSDictionary();
        // The PDOptionalContentGroup constructor expects the dictionary to contain at least /Type /OCG.
        // Without this, getDictionaryObject(COSName.TYPE) returns null, leading to a NullPointerException
        // when Object.equals() is called on the null return value.
        dictionary.setItem(COSName.TYPE, COSName.OCG);
        PDOptionalContentGroup ocg = new PDOptionalContentGroup(dictionary);
        COSName firstResult = instance.add(ocg);
        COSName secondResult = instance.add(ocg);
        Assertions.assertNotNull(firstResult);
        Assertions.assertNotNull(secondResult);
        Assertions.assertSame(firstResult, secondResult);
    }

    @Test
    void add_samePDPropertyListTwice_returnsSameCOSName() throws Exception
    {
        PDResources instance = new PDResources();
        COSDictionary dictionary = new COSDictionary();
        PDPropertyList propertyList = PDPropertyList.create(dictionary);
        COSName firstResult = instance.add(propertyList);
        COSName secondResult = instance.add(propertyList);
        Assertions.assertNotNull(firstResult);
        Assertions.assertNotNull(secondResult);
        Assertions.assertSame(firstResult, secondResult);
    }
}