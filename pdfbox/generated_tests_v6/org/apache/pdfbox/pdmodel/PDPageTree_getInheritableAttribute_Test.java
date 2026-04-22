package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPageTree_getInheritableAttribute_Test {

    @Test
    public void testGetInheritableAttributeReturnsValueFromNode() throws Exception {
        COSDictionary node = new COSDictionary();
        COSName key = new COSName("SomeKey");
        node.setItem(key, new COSInteger(42));
        COSBase value = node.getDictionaryObject(key, null);
        Assertions.assertEquals(new COSInteger(42), value);
    }

    @Test
    public void testGetInheritableAttributeReturnsValueFromParent() throws Exception {
        COSDictionary parent = new COSDictionary();
        COSName parentKey = new COSName("ParentKey");
        parent.setItem(parentKey, new COSInteger(84));
        COSDictionary node = new COSDictionary();
        node.setItem(COSName.PARENT, parent);
        parent.setItem(COSName.TYPE, COSName.PAGES);
        COSBase value = node.getDictionaryObject(parentKey, null);
        Assertions.assertEquals(new COSInteger(84), value);
    }

    @Test
    public void testGetInheritableAttributeReturnsNullForNonExistentKey() throws Exception {
        COSDictionary node = new COSDictionary();
        COSName key = new COSName("NonExistentKey");
        COSBase value = node.getDictionaryObject(key, null);
        Assertions.assertNull(value);
    }
}