package org.apache.pdfbox.pdmodel.common.function;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;

public class PDFunctionType3_getBounds_Test {

    @Test
    public void getBoundsReturnsCOSArrayWhenBoundsIsNull() throws IOException, URISyntaxException {
        PDFunctionType3 instance = new PDFunctionType3((COSBase) null);
        COSArray boundsArray = instance.getBounds();
        Assertions.assertNotNull(boundsArray);
    }

    @Test
    public void getBoundsReturnsSameCOSArrayOnSubsequentCalls() throws IOException, URISyntaxException {
        PDFunctionType3 instance = new PDFunctionType3((COSBase) null);
        COSArray firstCall = instance.getBounds();
        COSArray secondCall = instance.getBounds();
        Assertions.assertSame(firstCall, secondCall);
    }

    @Test
    public void getBoundsThrowsNullPointerExceptionWhenCalledOnNullInstance() throws Exception {
        PDFunctionType3 instance = new PDFunctionType3((COSBase) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getBounds());
    }
}