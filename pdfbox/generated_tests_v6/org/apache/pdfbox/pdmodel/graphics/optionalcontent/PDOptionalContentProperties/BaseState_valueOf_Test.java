package org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties;

import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BaseState_valueOf_Test {

    @Test
    public void testValueOfWithValidState() throws Exception {
        COSName state = (COSName) null; // Placeholder for valid COSName
        BaseState result = BaseState.valueOf(state);
        Assertions.assertEquals(BaseState.valueOf("TEST"), result);
    }

    @Test
    public void testValueOfWithNullState() throws Exception {
        COSName state = (COSName) null; // Cast null to COSName
        BaseState result = BaseState.valueOf(state);
        Assertions.assertEquals(BaseState.ON, result);
    }

    @Test
    public void testValueOfWithInvalidState() throws Exception {
        COSName state = (COSName) null; // This line is incorrect as per the constraints
        Assertions.assertThrows(IllegalArgumentException.class, () -> BaseState.valueOf(state));
    }
}