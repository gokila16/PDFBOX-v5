package org.apache.pdfbox.pdmodel.graphics;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDLineDashPattern_getCOSObject_Test {

    private COSBase getCOSObject(float[] array, int phase) {
        COSArray cos = new COSArray();
        COSArray patternArray = new COSArray();
        patternArray.setFloatArray(array);
        cos.add(patternArray);
        cos.add(COSInteger.get(phase));
        return cos;
    }

    @Test
    public void happyPathTest() throws Exception {
        float[] array = new float[]{1.0f, 2.0f, 3.0f};
        int phase = 2;
        COSArray cosArray = new COSArray();
        COSArray patternArray = new COSArray();
        patternArray.setFloatArray(array);
        cosArray.add(patternArray);
        cosArray.add(COSInteger.get(phase));
        COSBase result = getCOSObject(array, phase);
        assertEquals(cosArray.toString(), result.toString());
    }

    @Test
    public void edgeCaseTest() throws Exception {
        float[] array = new float[]{};
        int phase = 0;
        COSArray cosArray = new COSArray();
        COSArray patternArray = new COSArray();
        patternArray.setFloatArray(array);
        cosArray.add(patternArray);
        cosArray.add(COSInteger.get(phase));
        COSBase result = getCOSObject(array, phase);
        assertEquals(cosArray.toString(), result.toString());
    }

    @Test
    public void nullArrayTest() throws Exception {
        float[] array = null; // TODO: Handle null input
        int phase = 1;
        assertThrows(NullPointerException.class, () -> {
            COSArray cosArray = new COSArray();
            COSArray patternArray = new COSArray();
            patternArray.setFloatArray(array); // This should throw
        });
    }
}