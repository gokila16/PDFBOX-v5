package org.apache.pdfbox.text;

import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TextPosition_getDir_Test {

    @Test
    public void testGetDirReturnsZeroForLeftToRight() throws Exception {
        Matrix matrix = new Matrix(12, 0, 0, 12);
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", null, null, 0.0f, 0);
        float result = instance.getDir();
        Assertions.assertEquals(0, result);
    }

    @Test
    public void testGetDirReturnsNinetyForUp() throws Exception {
        Matrix matrix = new Matrix(0, 12, -12, 0);
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", null, null, 0.0f, 0);
        float result = instance.getDir();
        Assertions.assertEquals(90, result);
    }

    @Test
    public void testGetDirReturnsTwoSeventyForDown() throws Exception {
        Matrix matrix = new Matrix(0, -12, 12, 0);
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, matrix, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", null, null, 0.0f, 0);
        float result = instance.getDir();
        Assertions.assertEquals(270, result);
    }
}