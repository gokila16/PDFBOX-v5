package org.apache.pdfbox.pdmodel.graphics.pattern;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDShadingPattern;

public class PDShadingPattern_getExtendedGraphicsState_Test {

    @Test
    void getExtendedGraphicsState_initialCall_noGraphicsStateInCOSObject() throws Exception {
        // Setup:
        PDShadingPattern instance = new PDShadingPattern();
        // Assumption: A newly created PDShadingPattern instance using the default constructor
        // will have an internal COSDictionary that does not contain COSName.EXT_G_STATE,
        // thus instance.getCOSObject().getCOSDictionary(COSName.EXT_G_STATE) will return null.
        // Also, assumption: PDShadingPattern.getCOSObject() is a public method callable in setup.

        // Method calls:
        PDExtendedGraphicsState result = instance.getExtendedGraphicsState();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getExtendedGraphicsState_initialCall_withGraphicsStateInCOSObject() throws Exception {
        // Setup:
        PDShadingPattern instance = new PDShadingPattern();
        // Assumption: PDShadingPattern.getCOSObject() is a public method callable in setup.
        COSDictionary internalDict = instance.getCOSObject();
        COSDictionary graphicsStateDict = new COSDictionary();
        internalDict.setItem(COSName.EXT_G_STATE, graphicsStateDict);

        // Method calls:
        PDExtendedGraphicsState result = instance.getExtendedGraphicsState();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDExtendedGraphicsState.class, result);
    }

    @Test
    void getExtendedGraphicsState_subsequentCall_returnsCachedState() throws Exception {
        // Setup:
        PDShadingPattern instance = new PDShadingPattern();
        // Assumption: PDShadingPattern.getCOSObject() is a public method callable in setup.
        COSDictionary internalDict = instance.getCOSObject();
        COSDictionary graphicsStateDict = new COSDictionary();
        internalDict.setItem(COSName.EXT_G_STATE, graphicsStateDict);

        // Method calls:
        PDExtendedGraphicsState firstResult = instance.getExtendedGraphicsState();
        PDExtendedGraphicsState secondResult = instance.getExtendedGraphicsState();

        // Assertions:
        Assertions.assertNotNull(firstResult);
        Assertions.assertNotNull(secondResult);
        Assertions.assertSame(firstResult, secondResult);
    }
}