package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPageFitHeightDestination_setLeft_Test {

    private class PDPageFitHeightDestination {
        private COSArray array = new COSArray();

        public void setLeft(int x) {
            array.growToSize(3);
            if (x == -1) {
                array.set(2, null);
            } else {
                array.setInt(2, x);
            }
        }

        public COSArray getArray() {
            return array;
        }
    }

    @Test
    public void setLeftWithValidX() throws Exception {
        PDPageFitHeightDestination instance = new PDPageFitHeightDestination();
        int x = 5;
        instance.setLeft(x);
        COSArray array = instance.getArray();
        Assertions.assertEquals(5, array.getInt(2));
    }

    @Test
    public void setLeftWithNegativeOne() throws Exception {
        PDPageFitHeightDestination instance = new PDPageFitHeightDestination();
        int x = -1;
        instance.setLeft(x);
        COSArray array = instance.getArray();
        Assertions.assertNull(array.get(2));
    }

    @Test
    public void setLeftWithZero() throws Exception {
        PDPageFitHeightDestination instance = new PDPageFitHeightDestination();
        int x = 0;
        instance.setLeft(x);
        COSArray array = instance.getArray();
        Assertions.assertEquals(0, array.getInt(2));
    }
}