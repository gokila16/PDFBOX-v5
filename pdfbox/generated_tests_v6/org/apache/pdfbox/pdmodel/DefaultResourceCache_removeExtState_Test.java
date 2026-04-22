package org.apache.pdfbox.pdmodel;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class DefaultResourceCache_removeExtState_Test {

    @Test
    void removeExtState_happyPath() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((COSBase) null);
        // TODO: Add the necessary setup to populate extGStates with a valid PDExtendedGraphicsState for the given indirect.
        PDExtendedGraphicsState result = instance.removeExtState(indirect);
        Assertions.assertNotNull(result);
    }

    @Test
    void removeExtState_edgeCase_maxRemovalsReached() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((COSBase) null);
        // TODO: Add the necessary setup to populate removedExtGStates to reach maxRemovals.
        PDExtendedGraphicsState result = instance.removeExtState(indirect);
        Assertions.assertNull(result);
        // TODO: Add assertion to check that objectKey is in stableExtGStates.
    }

    @Test
    void removeExtState_nullInput() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        Assertions.assertThrows(NullPointerException.class, () -> instance.removeExtState((COSObject) null));
    }
}