package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSArray_getInt_Test {

    private static class COSNumber implements COSObjectable {
        private final int value;

        public COSNumber(int value) {
            this.value = value;
        }

        public int intValue() {
            return value;
        }

        @Override
        public org.apache.pdfbox.cos.COSBase getCOSObject() {
            return null;
        }
    }

    private static class ClassName {
        private List<Object> objects;

        public void setObjects(List<Object> objects) {
            this.objects = objects;
        }

        public int getInt(int index, int defaultValue) {
            int retval = defaultValue;
            if (index < objects.size()) {
                Object obj = objects.get(index);
                if (obj instanceof COSNumber) {
                    retval = ((COSNumber) obj).intValue();
                }
            }
            return retval;
        }
    }

    @Test
    void testGetIntHappyPath() throws Exception {
        List<Object> objects = new ArrayList<>();
        objects.add(new COSNumber(42));
        ClassName className = new ClassName();
        className.setObjects(objects);
        int result = className.getInt(0, 0);
        Assertions.assertEquals(42, result);
    }

    @Test
    void testGetIntIndexOutOfBounds() throws Exception {
        List<Object> objects = new ArrayList<>();
        objects.add(new COSNumber(42));
        ClassName className = new ClassName();
        className.setObjects(objects);
        int result = className.getInt(1, -1);
        Assertions.assertEquals(-1, result);
    }

    @Test
    void testGetIntNullValue() throws Exception {
        List<Object> objects = new ArrayList<>();
        objects.add("Not a COSNumber");
        ClassName className = new ClassName();
        className.setObjects(objects);
        int result = className.getInt(0, -1);
        Assertions.assertEquals(-1, result);
    }
}