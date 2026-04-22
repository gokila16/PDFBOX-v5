package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;

public class Matrix_toCOSArray_Test {

    @Test
    void toCOSArrayReturnsCorrectValuesForGeneralMatrix() throws Exception {
        // Scenario: Verify that `toCOSArray` returns a `COSArray` with the correct 6 float values representing a general transformation matrix.
        // Covers branches: Branch 1
        // Setup:
        // Assuming a constructor `Matrix(float a, float b, float c, float d, float e, float f)` exists
        // which sets the internal `single` array such that single[0]=a, single[1]=b, single[3]=c, single[4]=d, single[6]=e, single[7]=f.
        float m00 = 1.0f;
        float m10 = 2.0f;
        float m01 = 3.0f;
        float m11 = 4.0f;
        float m02 = 5.0f;
        float m12 = 6.0f;
        Matrix matrix = new Matrix(m00, m10, m01, m11, m02, m12);
        // Method calls:
        COSArray result = matrix.toCOSArray();
        // Assertions:
        Assertions.assertNotNull(result);
        // Assuming COSArray has a toCOSNumberFloatList() method as specified in the test plan.
        List<Float> floatList = result.toCOSNumberFloatList();
        Assertions.assertNotNull(floatList);
        Assertions.assertEquals(6, floatList.size());
        Assertions.assertEquals(m00, floatList.get(0), 0.0001f);
        Assertions.assertEquals(m10, floatList.get(1), 0.0001f);
        Assertions.assertEquals(m01, floatList.get(2), 0.0001f);
        Assertions.assertEquals(m11, floatList.get(3), 0.0001f);
        Assertions.assertEquals(m02, floatList.get(4), 0.0001f);
        Assertions.assertEquals(m12, floatList.get(5), 0.0001f);
    }

    @Test
    void toCOSArrayForIdentityMatrix() throws Exception {
        // Scenario: Verify that `toCOSArray` returns the correct values for an identity matrix.
        // Covers branches: Branch 1
        // Setup:
        // Assuming a default constructor `Matrix()` exists which initializes an identity matrix.
        Matrix matrix = new Matrix();
        // Method calls:
        COSArray result = matrix.toCOSArray();
        // Assertions:
        Assertions.assertNotNull(result);
        // Assuming COSArray has a toCOSNumberFloatList() method as specified in the test plan.
        List<Float> floatList = result.toCOSNumberFloatList();
        Assertions.assertNotNull(floatList);
        Assertions.assertEquals(6, floatList.size());
        Assertions.assertEquals(1.0f, floatList.get(0), 0.0001f);
        Assertions.assertEquals(0.0f, floatList.get(1), 0.0001f);
        Assertions.assertEquals(0.0f, floatList.get(2), 0.0001f);
        Assertions.assertEquals(1.0f, floatList.get(3), 0.0001f);
        Assertions.assertEquals(0.0f, floatList.get(4), 0.0001f);
        Assertions.assertEquals(0.0f, floatList.get(5), 0.0001f);
    }
}