package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDExtendedGraphicsState_setOverprintMode_Test {

    @Test
    void setOverprintMode_validInput() throws Exception {
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        Integer overprintMode = 0;
        instance.setOverprintMode(overprintMode);
        Assertions.assertEquals(0, instance.getDict().getInt(COSName.OPM));
    }

    @Test
    void setOverprintMode_nullInput() throws Exception {
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        instance.setOverprintMode((Integer) null);
        Assertions.assertFalse(instance.getDict().containsKey(COSName.OPM));
    }

    @Test
    void setOverprintMode_edgeCase() throws Exception {
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        Integer overprintMode = Integer.MAX_VALUE;
        instance.setOverprintMode(overprintMode);
        Assertions.assertEquals(Integer.MAX_VALUE, instance.getDict().getInt(COSName.OPM));
    }
}