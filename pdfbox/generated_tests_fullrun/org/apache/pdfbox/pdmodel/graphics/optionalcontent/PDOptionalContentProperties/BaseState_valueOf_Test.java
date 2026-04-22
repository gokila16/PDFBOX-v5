package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSName;

public class BaseState_valueOf_Test
{
    @Test
    void testValueOfNullState() throws Exception
    {
        COSName state = null;
        org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties.BaseState actualResult = org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties.BaseState.valueOf(state);
        Assertions.assertEquals(org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties.BaseState.ON, actualResult);
    }
}