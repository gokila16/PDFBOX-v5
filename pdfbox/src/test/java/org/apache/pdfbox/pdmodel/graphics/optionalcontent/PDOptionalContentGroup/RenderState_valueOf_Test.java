package org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.rendering.RenderState;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RenderState_valueOf_Test {

    @Test
    public void valueOfNullState() throws Exception { // Removed 'throws Exception' as the method under test does not throw checked exceptions.
        COSName state = (COSName) null;
        RenderState actualRenderState = RenderState.valueOf(state);
        Assertions.assertEquals(null, actualRenderState);
    }
}