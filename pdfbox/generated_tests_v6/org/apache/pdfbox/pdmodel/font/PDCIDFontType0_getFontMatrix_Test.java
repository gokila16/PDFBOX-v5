package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCIDFontType0_getFontMatrix_Test {

    @Test
    public void happyPathTest() throws Exception {
        PDCIDFontType0 instance = new PDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        List<Number> numbers = List.of(1.0, 0.0, 0.0, 1.0, 0.0, 0.0);
        CIDFontMock cidFontMock = new CIDFontMock(numbers);
        instance.cidFont = cidFontMock;
        Matrix result = instance.getFontMatrix();
        Assertions.assertNotNull(result);
        Assertions.assertArrayEquals(new float[]{1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f}, result.getValues());
    }

    @Test
    public void edgeCaseTest() throws Exception {
        PDCIDFontType0 instance = new PDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        Matrix result = instance.getFontMatrix();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(new Matrix(0.001f, 0, 0, 0.001f, 0, 0), result);
    }

    @Test
    public void invalidNumbersTest() throws Exception {
        PDCIDFontType0 instance = new PDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        List<Number> numbers = List.of(1.0, 0.0); // Less than 6 numbers
        CIDFontMock cidFontMock = new CIDFontMock(numbers);
        instance.cidFont = cidFontMock;
        Matrix result = instance.getFontMatrix();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(new Matrix(0.001f, 0, 0, 0.001f, 0, 0), result);
    }

    private static class CIDFontMock {
        private final List<Number> numbers;

        public CIDFontMock(List<Number> numbers) {
            this.numbers = numbers;
        }

        public List<Number> getFontMatrix() {
            return numbers;
        }
    }
}