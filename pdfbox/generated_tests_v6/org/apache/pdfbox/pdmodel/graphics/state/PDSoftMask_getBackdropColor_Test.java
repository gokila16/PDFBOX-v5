package org.apache.pdfbox.pdmodel.graphics.state;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSoftMask_getBackdropColor_Test {

    @Test
    public void getBackdropColorReturnsBackdropColorWhenNotNull() throws IOException {
        PDSoftMask instance = new PDSoftMask((COSDictionary) null);
        COSArray backdropColorArray = new COSArray(); 
        instance.getCOSObject().set(COSName.BC, backdropColorArray); // Set backdropColor using public API
        COSArray result = instance.getBackdropColor();
        Assertions.assertSame(backdropColorArray, result);
    }

    @Test
    public void getBackdropColorReturnsNullWhenBackdropColorIsNotSet() throws IOException {
        PDSoftMask instance = new PDSoftMask((COSDictionary) null);
        COSArray result = instance.getBackdropColor();
        Assertions.assertNull(result);
    }

    @Test
    public void getBackdropColorSetsBackdropColorWhenNull() throws IOException {
        PDSoftMask instance = new PDSoftMask((COSDictionary) null);
        COSArray backdropColorArray = new COSArray(); 
        instance.getCOSObject().set(COSName.BC, backdropColorArray); // Set backdropColor using public API
        COSArray result = instance.getBackdropColor();
        Assertions.assertSame(backdropColorArray, result);
    }
}