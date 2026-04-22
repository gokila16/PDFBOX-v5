package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import org.apache.pdfbox.cos.COSBase;

public class DefaultResourceCache_getPattern_Test
{
    // Assuming DefaultResourceCache exists in the same package or is imported
    // and has the necessary methods:
    // - public DefaultResourceCache()
    // - public void put(COSObject indirect, PDAbstractPattern pattern)
    // - public PDAbstractPattern getPattern(COSObject indirect)

    @Test
    void getPatternWhenPatternDoesNotExist() throws Exception
    {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((COSBase)null);
        PDAbstractPattern result = instance.getPattern(indirect);
        Assertions.assertNull(result);
    }

    @Test
    void getPatternWhenPatternExistsButIsNull() throws Exception
    {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((COSBase)null);
        instance.put(indirect, (PDAbstractPattern)null);
        PDAbstractPattern result = instance.getPattern(indirect);
        Assertions.assertNull(result);
    }
}