package org.apache.pdfbox.pdmodel.common.function;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.common.PDRange;

public class PDFunctionType0_eval_Test {

    @Test
    public void happyPathEvalTest() throws IOException {
        PDFunctionType0 instance = new PDFunctionType0((COSBase) null);
        float[] input = new float[]{0.5f, 1.0f, 0.0f};
        float[] outputValues = instance.eval(input);
        float expectedValue1 = 0.0f; // Replace with actual expected value
        float expectedValue2 = 1.0f; // Replace with actual expected value
        float expectedValue3 = 0.5f; // Replace with actual expected value
        Assertions.assertArrayEquals(new float[]{expectedValue1, expectedValue2, expectedValue3}, outputValues);
    }

    @Test
    public void edgeCaseEmptyInputTest() throws IOException {
        PDFunctionType0 instance = new PDFunctionType0((COSBase) null);
        float[] input = new float[0];
        float[] outputValues = instance.eval(input);
        Assertions.assertArrayEquals(new float[0], outputValues);
    }

    @Test
    public void expectedExceptionOnMissingDecodeTest() throws Exception {
        PDFunctionType0 instance = new PDFunctionType0((COSBase) null);
        float[] input = new float[]{1.0f};
        Assertions.assertThrows(IOException.class, () -> instance.eval(input));
    }
}