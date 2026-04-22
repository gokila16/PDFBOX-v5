package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.ArrayIndexOutOfBoundsException;
import java.lang.NullPointerException;

public class PDVisibleSigBuilder_createFormatterRectangle_Test {

    @Test
    void testCreateFormatterRectangle_nullParams_throwsNullPointerException() {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        Assertions.assertThrows(NullPointerException.class, () -> instance.createFormatterRectangle(null));
    }

    @Test
    void testCreateFormatterRectangle_insufficientParams_throwsArrayIndexOutOfBoundsException() {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, () -> instance.createFormatterRectangle(new int[0]));
    }
}