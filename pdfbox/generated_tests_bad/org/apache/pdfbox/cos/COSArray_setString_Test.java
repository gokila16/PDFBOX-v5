package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class COSArray_setString_Test
{
    @Test
    void setStringWithNonNullValue() throws Exception
    {
        // Setup
        org.apache.pdfbox.cos.COSArray arr = new org.apache.pdfbox.cos.COSArray();
        arr.add( (org.apache.pdfbox.cos.COSBase) null );

        // Method calls
        arr.setString( 0, "testString" );

        // Assertions
        org.apache.pdfbox.cos.COSBase result = arr.get( 0 );
        Assertions.assertNotNull( result );
        Assertions.assertTrue( result instanceof org.apache.pdfbox.cos.COSString );
        org.apache.pdfbox.cos.COSString cosStringResult = (org.apache.pdfbox.cos.COSString) result;
        String actualString = cosStringResult.getString();
        Assertions.assertEquals( "testString", actualString );
    }

    @Test
    void setStringWithNullValue() throws Exception
    {
        // Setup
        org.apache.pdfbox.cos.COSArray arr = new org.apache.pdfbox.cos.COSArray();
        arr.add( new org.apache.pdfbox.cos.COSString("initialString") );

        // Method calls
        arr.setString( 0, (String) null );

        // Assertions
        org.apache.pdfbox.cos.COSBase result = arr.get( 0 );
        Assertions.assertNull( result );
    }
}