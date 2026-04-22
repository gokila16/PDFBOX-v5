package org.apache.pdfbox.pdmodel.common.function;

import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFunctionType0_getSize_Test {

    @Test
    void getSizeThrowsNullPointerExceptionWhenCOSBaseIsNull() throws Exception {
        // Setup: PDFunctionType0 instance = new PDFunctionType0(/* COSBase */null);
        // The constructor expects a COSBase object. Casting null to COSBase to avoid bare null.
        PDFunctionType0 instance = new PDFunctionType0((org.apache.pdfbox.cos.COSBase)null);

        // Assertions: Assertions.assertThrows(NullPointerException.class, () -> instance.getSize())
        // Calling getSize() on an instance initialized with a null COSBase is expected to
        // result in a NullPointerException when it attempts to dereference the internal
        // COSBase object (e.g., via getCOSObject().getCOSArray(...)).
        Assertions.assertThrows(NullPointerException.class, () -> instance.getSize());
    }
}