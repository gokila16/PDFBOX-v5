package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.InputStream;
import java.io.ByteArrayInputStream;

public class PDVisibleSignDesigner_formatterRectangleParameters_Test {

    @Test
    void setsFormatterRectangleParametersWithValidArray() throws Exception {
        // Setup:
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(new ByteArrayInputStream(new byte[1]));
        int[] inputParameters = new int[]{10, 20, 30, 40};

        // Method calls:
        PDVisibleSignDesigner result = instance.formatterRectangleParameters(inputParameters);

        // Assertions:
        Assertions.assertSame(instance, result);
        // Cannot assert the value of formatterRectangleParameters directly as it has private access.
    }

    @Test
    void setsFormatterRectangleParametersWithEmptyArray() throws Exception {
        // Setup:
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(new ByteArrayInputStream(new byte[1]));
        int[] inputParameters = new int[0];

        // Method calls:
        PDVisibleSignDesigner result = instance.formatterRectangleParameters(inputParameters);

        // Assertions:
        Assertions.assertSame(instance, result);
        // Cannot assert the value of formatterRectangleParameters directly as it has private access.
    }

    @Test
    void setsFormatterRectangleParametersWithNullArray() throws Exception {
        // Setup:
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(new ByteArrayInputStream(new byte[1]));
        int[] inputParameters = (int[]) null;

        // Method calls:
        PDVisibleSignDesigner result = instance.formatterRectangleParameters(inputParameters);

        // Assertions:
        Assertions.assertSame(instance, result);
        // Cannot assert the value of formatterRectangleParameters directly as it has private access.
    }
}