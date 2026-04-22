package org.apache.pdfbox.pdmodel.graphics.pattern;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShadingType1; // Assuming PDShadingType1 is a concrete implementation of PDShading
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDShadingPattern_getExtendedGraphicsState_Test {

    @Test
    public void happyPathGetExtendedGraphicsState() throws IOException, URISyntaxException {
        COSDictionary base = new COSDictionary();
        PDShading instance = new PDShadingType1(); // Use a concrete implementation of PDShading
        instance.getCOSObject().setItem(COSName.EXT_G_STATE, base);
        PDExtendedGraphicsState result = instance.getExtendedGraphicsState();
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof PDExtendedGraphicsState);
    }

    @Test
    public void edgeCaseGetExtendedGraphicsStateWithNullCOSDictionary() throws IOException, URISyntaxException {
        PDShading instance = new PDShadingType1(); // Use a concrete implementation of PDShading
        PDExtendedGraphicsState result = instance.getExtendedGraphicsState();
        Assertions.assertNull(result);
    }

    @Test
    public void expectedExceptionGetExtendedGraphicsState() throws Exception {
        PDShading instance = new PDShadingType1(); // Use a concrete implementation of PDShading
        Assertions.assertThrows(NullPointerException.class, () -> instance.getExtendedGraphicsState());
    }
}