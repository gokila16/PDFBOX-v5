package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSInteger;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDStructureElement_setRevisionNumber_Test {

    @Test
    public void testSetRevisionNumberHappyPath() throws Exception {
        COSObject cosObject = new COSObject(new COSDictionary(), new COSInteger(1));
        MyClass myClass = new MyClass(cosObject);
        myClass.setRevisionNumber(5);
        assertEquals(5, cosObject.getCOSObject().getInt(COSName.R));
    }

    @Test
    public void testSetRevisionNumberEdgeCase() throws Exception {
        COSObject cosObject = new COSObject(new COSDictionary(), new COSInteger(1));
        MyClass myClass = new MyClass(cosObject);
        myClass.setRevisionNumber(0);
        assertEquals(0, cosObject.getCOSObject().getInt(COSName.R));
    }

    @Test
    public void testSetRevisionNumberThrowsException() throws Exception {
        COSObject cosObject = new COSObject(new COSDictionary(), new COSInteger(1));
        MyClass myClass = new MyClass(cosObject);
        assertThrows(IllegalArgumentException.class, () -> myClass.setRevisionNumber(-1));
    }
}