package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;

public class COSArray_addAll_1_Test {

    @Test
    public void addAll_nonEmptySourceToNonEmptyTarget_elementsAppendedAndSizeUpdated() throws Exception {
        // Setup:
        COSArray targetArray = new COSArray();
        COSInteger targetElement1 = COSInteger.ZERO;
        targetArray.add(targetElement1);
        COSArray sourceArray = new COSArray();
        COSName sourceElement1 = COSName.THREADS;
        sourceArray.add(sourceElement1);
        COSInteger sourceElement2 = COSInteger.ZERO;
        sourceArray.add(sourceElement2);

        // Method calls:
        targetArray.addAll(sourceArray);

        // Assertions:
        int expectedSize = 3;
        int actualSize = targetArray.size();
        Assertions.assertEquals(expectedSize, actualSize);
    }

    @Test
    public void addAll_emptySourceToNonEmptyTarget_targetUnchanged() throws Exception {
        // Setup:
        COSArray targetArray = new COSArray();
        COSInteger targetElement1 = COSInteger.ZERO;
        targetArray.add(targetElement1);
        COSArray emptySourceArray = new COSArray();

        // Method calls:
        targetArray.addAll(emptySourceArray);

        // Assertions:
        int expectedSize = 1;
        int actualSize = targetArray.size();
        Assertions.assertEquals(expectedSize, actualSize);
    }

    @Test
    public void addAll_nullSourceToNonEmptyTarget_targetUnchangedAndNoException() throws Exception {
        // Setup:
        COSArray targetArray = new COSArray();
        COSInteger targetElement1 = COSInteger.ZERO;
        targetArray.add(targetElement1);
        COSArray nullSourceArray = (COSArray) null;

        // Method calls:
        targetArray.addAll(nullSourceArray);

        // Assertions:
        int expectedSize = 1;
        int actualSize = targetArray.size();
        Assertions.assertEquals(expectedSize, actualSize);
        Assertions.assertNotNull(targetArray);
    }
}