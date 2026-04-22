package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible.PDVisibleSignDesigner;

public class PDVisibleSignDesigner_formatterRectangleParameters_Test {

    @Test
    public void formatterRectangleParameters_happyPath() throws IOException {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        int[] formatterRectangleParameters = new int[0];
        PDVisibleSignDesigner result = instance.formatterRectangleParameters(formatterRectangleParameters);
        Assertions.assertNotNull(result);
    }

    @Test
    public void formatterRectangleParameters_emptyArray() throws IOException {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        int[] formatterRectangleParameters = new int[0];
        PDVisibleSignDesigner result = instance.formatterRectangleParameters(formatterRectangleParameters);
        Assertions.assertNotNull(result);
    }

    @Test
    public void formatterRectangleParameters_nullInput() throws Exception {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.formatterRectangleParameters((int[]) null));
    }
}