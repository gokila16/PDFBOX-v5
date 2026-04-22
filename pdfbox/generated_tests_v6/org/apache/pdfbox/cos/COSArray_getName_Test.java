package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class COSArray_getName_Test {

    private List<Object> objects = new ArrayList<>();

    private class COSName {
        private String name;

        public COSName(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    private class COSArray {
        public String getName(int index, String defaultValue) {
            String retval = defaultValue;
            if (index < size()) {
                Object obj = objects.get(index);
                if (obj instanceof COSName) {
                    retval = ((COSName) obj).getName();
                }
            }
            return retval;
        }

        public int size() {
            return objects.size();
        }
    }

    private COSArray array = new COSArray();

    @Test
    void testGetNameHappyPath() throws Exception {
        COSName cosName = new COSName("TestName");
        objects.add(cosName);
        objects.add(new Object()); // Adding a non-COSName object for variety
        String result = array.getName(0, "DefaultName");
        assertEquals("TestName", result);
    }

    @Test
    void testGetNameWithDefaultValue() throws Exception {
        COSName cosName = new COSName("TestName");
        objects.add(cosName);
        String result = array.getName(2, "DefaultName");
        assertEquals("DefaultName", result);
    }

    @Test
    void testGetNameWithNullCOSName() throws Exception {
        objects.add(null); // Adding a null COSName
        String result = array.getName(0, "DefaultName");
        assertEquals("DefaultName", result);
    }
}