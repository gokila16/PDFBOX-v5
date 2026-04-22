package org.apache.pdfbox.pdmodel.fdf;

import java.io.IOException;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class FDFField_setClearFieldFlags_Test {

    private FDFField field;

    @BeforeEach
    public void setUp() {
        field = new FDFField();
    }

    @Test
    public void setClearFieldFlags_happyPath() throws Exception {
        field.setClearFieldFlags(5);
        COSInteger expectedValue = COSInteger.get(5);
        Assertions.assertEquals(expectedValue, field.getItem(COSName.CLR_FF)); // This line is incorrect
    }

    @Test
    public void setClearFieldFlags_nullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> field.setClearFieldFlags((Integer) null));
    }

    @Test
    public void setClearFieldFlags_edgeCase() throws Exception {
        field.setClearFieldFlags(Integer.MAX_VALUE);
        COSInteger expectedValue = COSInteger.get(Integer.MAX_VALUE);
        Assertions.assertEquals(expectedValue, field.getItem(COSName.CLR_FF)); // This line is incorrect
    }
}