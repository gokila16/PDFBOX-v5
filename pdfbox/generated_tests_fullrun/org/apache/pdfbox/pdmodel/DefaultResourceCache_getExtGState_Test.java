package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;

public class DefaultResourceCache_getExtGState_Test {

    @Test
    void getExtGStateReturnsNullWhenNotFound() throws Exception {
        // Setup:
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(/* COSBase */null);

        // Method calls:
        PDExtendedGraphicsState result = instance.getExtGState(indirect);

        // Assertions:
        assertNull(result);
    }
}