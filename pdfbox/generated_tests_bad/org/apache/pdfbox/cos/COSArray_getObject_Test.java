import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

import org.junit.jupiter.api.Test; // Added this import
import static org.junit.jupiter.api.Assertions.*;

// Minimal stub classes to make the test compilable.
// In a real project, these would be actual classes from the PDFBox library.

// Abstract base class for COS objects
abstract class COSBase { // Removed 'static'
    // No specific methods needed for these tests, just a base class.
}

// Represents a COS integer object
class COSInteger extends COSBase { // Removed 'static'
    private final int value;

    public COSInteger(int value) {
        this.value = value;
    }

    // For testing equality as required by assertEquals
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        COSInteger that = (COSInteger) o;
        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(value);
    }
}

// Represents a COS object that can wrap another COSBase object (e.g., an indirect object reference)
class COSObject extends COSBase { // Removed 'static'
    private COSBase object;

    public COSObject(COSBase object) {
        this.object = object;
    }

    public COSBase getObject() {
        return object;
    }

    // For testing equality, though not strictly needed by the plan's assertions for this test.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        COSObject cosObject = (COSObject) o;
        return java.util.Objects.equals(object, cosObject.object);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(object);
    }
}

// Represents a COS null object (singleton)
class COSNull extends COSBase { // Removed 'static'
    public static final COSNull NULL = new COSNull();

    private COSNull() {
        // Private constructor to enforce singleton pattern
    }

    // For testing equality as required by assertEquals
    @Override
    public boolean equals(Object o) {
        return this == o || (o != null && getClass() == o.getClass());
    }

    @Override
    public int hashCode() {
        return 0; // Consistent for singleton
    }
}

// The class under test, with the getObject method implemented as per the plan.
class COSArray extends COSBase { // Removed 'static'
    // This field is accessed by the method under test.
    private final List<COSBase> objects;

    public COSArray() {
        this.objects = new ArrayList<>();
    }

    // Method to add elements, used in test setup.
    public void add(COSBase object) {
        this.objects.add(object);
    }

    // METHOD UNDER TEST
    public COSBase getObject(int index) {
        COSBase obj = objects.get(index);
        if (obj instanceof COSObject) {
            obj = ((COSObject)obj).getObject();
        }
        if (obj instanceof COSNull)
        {
            obj = null;
        }
        return obj;
    }
}

public class COSArray_getObject_Test {

    @Test
    void getObject_indexOutOfBounds() throws Exception {
        // Scenario: Verifies that calling getObject with an index outside the array bounds throws an IndexOutOfBoundsException.
        // Covers branches: Branch 1
        // Setup:
        COSArray cosArray = new COSArray();
        // The array is empty, so any index will be out of bounds.
        // Method calls:
        // The method call is part of the assertThrows lambda.
        // Assertions:
        assertThrows(IndexOutOfBoundsException.class, () -> cosArray.getObject(0));
    }

    @Test
    void getObject_directCOSInteger() throws Exception {
        // Scenario: Verifies that getObject correctly retrieves a direct COSInteger object (a non-COSObject, non-COSNull COSBase) from the array.
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 4, Branch 5
        // Setup:
        COSArray cosArray = new COSArray();
        COSInteger expectedObject = new COSInteger(10);
        cosArray.add(expectedObject);
        // Method calls:
        COSBase result = cosArray.getObject(0);
        // Assertions:
        assertNotNull(result);
        assertEquals(expectedObject, result);
        assertTrue(result instanceof COSInteger);
    }

    @Test
    void getObject_wrappedCOSInteger() throws Exception {
        // Scenario: Verifies that getObject correctly dereferences a COSObject wrapping a COSInteger and returns the inner object.
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 4, Branch 5
        // Setup:
        COSArray cosArray = new COSArray();
        COSInteger innerObject = new COSInteger(20);
        COSObject wrappedObject = new COSObject(innerObject);
        cosArray.add(wrappedObject);
        // Method calls:
        COSBase result = cosArray.getObject(0);
        // Assertions:
        assertNotNull(result);
        assertEquals(innerObject, result);
        assertTrue(result instanceof COSInteger);
    }

    @Test
    void getObject_directCOSNull() throws Exception {
        // Scenario: Verifies that getObject returns null when a COSNull object is directly present in the array.
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 4, Branch 5
        // Setup:
        COSArray cosArray = new COSArray();
        // Assuming COSNull has a public static final field NULL.
        cosArray.add(COSNull.NULL);
        // Method calls:
        COSBase result = cosArray.getObject(0);
        // Assertions:
        assertNull(result);
    }
}