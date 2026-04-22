import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.NullPointerException;

// Minimal mock classes required for compilation of the test.
// These are placed here because the problem statement implies their existence
// and requires a compilable unit without external dependencies beyond specified imports.

// Base class for COS objects, as typically found in PDFBox.
// No specific implementation needed for this test beyond being a type.
class COSBase {
}

// Mock COSFloat class to satisfy the test requirements.
// It needs a constructor and a floatValue() method.
class COSFloat extends COSBase {
    private float value;

    public COSFloat(float value) {
        this.value = value;
    }

    public float floatValue() {
        return value;
    }
}

// Mock COSArray class, including the method under test.
// It needs a constructor, clear(), add(), size(), and get() methods.
class COSArray extends COSBase {
    // Using fully qualified names for List and ArrayList as they are not in PLANNED IMPORTS
    private java.util.List<COSBase> objects = new java.util.ArrayList<>();

    public COSArray() {
        // Default constructor
    }

    public void clear() {
        objects.clear();
    }

    public void add(COSBase object) {
        objects.add(object);
    }

    public int size() {
        return objects.size();
    }

    public COSBase get(int index) {
        return objects.get(index);
    }

    // The method under test, copied verbatim from the problem description
    public void setFloatArray( float[] value ) {
        this.clear();
        for (float aValue : value)
        {
            add(new COSFloat(aValue));
        }
    }
}

public class COSArray_setFloatArray_Test {

    @Test
    public void setFloatArrayWithMultipleElements() throws Exception {
        // Setup:
        COSArray testArray = new COSArray();
        testArray.add(new COSFloat(10.0f)); // to ensure clear() is effective
        float[] inputFloats = new float[] { 1.1f, 2.2f, 3.3f };

        // Method calls:
        testArray.setFloatArray(inputFloats);

        // Assertions:
        int actualSize = testArray.size();
        Assertions.assertEquals(3, actualSize);

        COSBase firstElementBase = testArray.get(0);
        COSFloat firstElement = (COSFloat) firstElementBase;
        float firstValue = firstElement.floatValue();
        Assertions.assertEquals(1.1f, firstValue, 0.0001f);

        COSBase secondElementBase = testArray.get(1);
        COSFloat secondElement = (COSFloat) secondElementBase;
        float secondValue = secondElement.floatValue();
        Assertions.assertEquals(2.2f, secondValue, 0.0001f);

        COSBase thirdElementBase = testArray.get(2);
        COSFloat thirdElement = (COSFloat) thirdElementBase;
        float thirdValue = thirdElement.floatValue();
        Assertions.assertEquals(3.3f, thirdValue, 0.0001f);
    }

    @Test
    public void setFloatArrayWithEmptyArray() throws Exception {
        // Setup:
        COSArray testArray = new COSArray();
        testArray.add(new COSFloat(10.0f)); // to ensure clear() is effective
        float[] inputFloats = new float[] {};

        // Method calls:
        testArray.setFloatArray(inputFloats);

        // Assertions:
        int actualSize = testArray.size();
        Assertions.assertEquals(0, actualSize);
    }

    @Test
    public void setFloatArrayWithNullArray() throws Exception {
        // Setup:
        COSArray testArray = new COSArray();
        float[] inputFloats = null;

        // Method calls & Assertions:
        Assertions.assertThrows(java.lang.NullPointerException.class, () -> {
            testArray.setFloatArray(inputFloats);
        });
    }
}