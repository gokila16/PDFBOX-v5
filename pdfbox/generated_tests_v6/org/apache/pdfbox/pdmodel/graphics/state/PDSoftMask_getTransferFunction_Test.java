package org.apache.pdfbox.pdmodel.graphics.state;

import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDSoftMask_getTransferFunction_Test {

    @Test
    public void happyPathGetTransferFunction() throws IOException {
        PDSoftMask instance = new PDSoftMask(new COSDictionary());
        COSBase cosTF = instance.getCOSObject().getDictionaryObject(COSName.TR);
        PDFunction transferFunction = PDFunction.create(cosTF);
        Assertions.assertNotNull(transferFunction);
    }

    @Test
    public void nullTransferFunction() throws IOException {
        PDSoftMask instance = new PDSoftMask(new COSDictionary());
        COSBase cosTF = instance.getCOSObject().getDictionaryObject(COSName.TR);
        Assertions.assertThrows(IOException.class, () -> PDFunction.create(cosTF));
    }

    @Test
    public void transferFunctionNotAvailable() throws IOException {
        PDSoftMask instance = new PDSoftMask(new COSDictionary());
        PDFunction transferFunction = instance.getTransferFunction();
        Assertions.assertNull(transferFunction);
    }
}