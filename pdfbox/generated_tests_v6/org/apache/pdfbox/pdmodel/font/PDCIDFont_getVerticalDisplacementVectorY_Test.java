package org.apache.pdfbox.pdmodel.font;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCIDFont_getVerticalDisplacementVectorY_Test {

    private final Map<Integer, Float> verticalDisplacementY = new HashMap<>();
    private final float[] dw2 = new float[]{0.0f, 15.0f};
    private final PDCIDFont receiver = new PDCIDFontImpl(verticalDisplacementY, dw2); // Use a concrete implementation

    @Test
    public void happyPathTest() throws Exception {
        verticalDisplacementY.put(1, 5.0f);
        verticalDisplacementY.put(2, 10.0f);
        int code = 1; // Example character code
        float result = receiver.getVerticalDisplacementVectorY(code);
        Assertions.assertEquals(5.0f, result);
    }

    @Test
    public void edgeCaseTest() throws Exception {
        int code = 3; // Example character code that does not map to a valid CID
        float result = receiver.getVerticalDisplacementVectorY(code);
        Assertions.assertEquals(15.0f, result);
    }

    @Test
    public void nullInputTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> receiver.getVerticalDisplacementVectorY((Integer) null));
    }
}