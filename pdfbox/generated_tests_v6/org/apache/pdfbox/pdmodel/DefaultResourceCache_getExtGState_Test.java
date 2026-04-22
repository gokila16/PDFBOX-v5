package org.apache.pdfbox.pdmodel;

import java.lang.ref.SoftReference;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class DefaultResourceCache_getExtGState_Test {

    @Test
    void getExtGState_happyPath() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((COSBase) null);
        // TODO: Add PDExtendedGraphicsState to instance.extGStates with indirect as key
        PDExtendedGraphicsState result = instance.getExtGState(indirect);
        Assertions.assertNotNull(result);
    }

    @Test
    void getExtGState_nullIndirect() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        Assertions.assertThrows(NullPointerException.class, () -> instance.getExtGState(null));
    }

    @Test
    void getExtGState_noMatchingIndirect() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((COSBase) null);
        PDExtendedGraphicsState result = instance.getExtGState(indirect);
        Assertions.assertNull(result);
    }
}