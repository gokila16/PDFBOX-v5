package org.apache.pdfbox.text;

import org.apache.pdfbox.text.TextPosition;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TextPosition_getYDirAdj_Test {

    private final float pageHeight = 100.0f; // Example page height
    private final float pageWidth = 100.0f; // Example page width

    @Test
    public void happyPathTest() throws Exception {
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", null, null, 0.0f, 0);
        float dir = instance.getDir();
        float yLowerLeft = instance.getYLowerLeftRot(dir); // This line needs to be corrected
        float adjustedY = instance.getYDirAdj();
        Assertions.assertEquals(pageHeight - yLowerLeft, adjustedY);
    }

    @Test
    public void edgeCaseTest() throws Exception {
        TextPosition instance = new TextPosition(0, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, "test", null, null, 0.0f, 0);
        float dir = instance.getDir();
        float yLowerLeft = instance.getYLowerLeftRot(dir); // This line needs to be corrected
        float adjustedY = instance.getYDirAdj();
        Assertions.assertEquals(pageHeight - yLowerLeft, adjustedY);
    }

    @Test
    public void nullInputTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> {
            TextPosition instance = null;
            instance.getYDirAdj();
        });
    }
}