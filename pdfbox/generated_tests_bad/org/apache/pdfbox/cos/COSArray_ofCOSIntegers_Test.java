import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

// Minimal mock classes for compilation purposes, as they are part of the SUT's API
// and are used in the test plan, but not provided externally.
// In a real project, these would be in separate files.
abstract class COSBase {}

class COSInteger extends COSBase {
    private final long value;
    private COSInteger(long value) { this.value = value; }
    public static COSInteger get(long value) { return new COSInteger(value); }
    public int intValue() { return (int) value; }
    public long longValue() { return value; }
}

class COSArray extends COSBase {
    private final List<COSBase> elements = new ArrayList<>();

    public COSArray() {}

    public void add(COSBase element) {
        elements.add(element);
    }

    public int size() {
        return elements.size();
    }

    public COSBase get(int index) {
        return elements.get(index);
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    // Method under test, copied verbatim from the plan
    public static COSArray ofCOSIntegers(List<Integer> integer) {
        COSArray retval = new COSArray();
        integer.forEach(s -> retval.add(COSInteger.get(s.longValue())));
        return retval;
    }
}

public class COSArray_ofCOSIntegers_Test {

    @Test
    public void ofCOSIntegersWithMultiplePositiveElements() throws Exception {
        // Scenario: Verifies that a COSArray is correctly created from a list of multiple positive integers.
        // Covers branches: Branch 1 (taken path)
        // Setup:
        List<Integer> inputList = new ArrayList<>();
        inputList.add(10);
        inputList.add(200);
        inputList.add(3000);
        // Method calls:
        COSArray result = COSArray.ofCOSIntegers(inputList);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.size());
        COSBase element0 = result.get(0);
        Assertions.assertTrue(element0 instanceof COSInteger);
        COSInteger cosInt0 = (COSInteger) element0;
        Assertions.assertEquals(10, cosInt0.intValue());
        COSBase element1 = result.get(1);
        Assertions.assertTrue(element1 instanceof COSInteger);
        COSInteger cosInt1 = (COSInteger) element1;
        Assertions.assertEquals(200, cosInt1.intValue());
        COSBase element2 = result.get(2);
        Assertions.assertTrue(element2 instanceof COSInteger);
        COSInteger cosInt2 = (COSInteger) element2;
        Assertions.assertEquals(3000, cosInt2.intValue());
    }

    @Test
    public void ofCOSIntegersWithSingleElement() throws Exception {
        // Scenario: Verifies that a COSArray is correctly created from a list containing a single integer.
        // Covers branches: Branch 1 (taken path)
        // Setup:
        List<Integer> inputList = new ArrayList<>();
        inputList.add(42);
        // Method calls:
        COSArray result = COSArray.ofCOSIntegers(inputList);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        COSBase element0 = result.get(0);
        Assertions.assertTrue(element0 instanceof COSInteger);
        COSInteger cosInt0 = (COSInteger) element0;
        Assertions.assertEquals(42, cosInt0.intValue());
    }

    @Test
    public void ofCOSIntegersWithMixedElements() throws Exception {
        // Scenario: Verifies that a COSArray is correctly created from a list of positive, negative, and zero integers.
        // Covers branches: Branch 1 (taken path)
        // Setup:
        List<Integer> inputList = new ArrayList<>();
        inputList.add(100);
        inputList.add(-50);
        inputList.add(0);
        // Method calls:
        COSArray result = COSArray.ofCOSIntegers(inputList);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.size());
        COSBase element0 = result.get(0);
        Assertions.assertTrue(element0 instanceof COSInteger);
        COSInteger cosInt0 = (COSInteger) element0;
        Assertions.assertEquals(100, cosInt0.intValue());
        COSBase element1 = result.get(1);
        Assertions.assertTrue(element1 instanceof COSInteger);
        COSInteger cosInt1 = (COSInteger) element1;
        Assertions.assertEquals(-50, cosInt1.intValue());
        COSBase element2 = result.get(2);
        Assertions.assertTrue(element2 instanceof COSInteger);
        COSInteger cosInt2 = (COSInteger) element2;
        Assertions.assertEquals(0, cosInt2.intValue());
    }

    @Test
    public void ofCOSIntegersWithEmptyList() throws Exception {
        // Scenario: Verifies that an empty COSArray is returned when an empty list is provided.
        // Covers branches: Branch 1 (not-taken path)
        // Setup:
        List<Integer> inputList = new ArrayList<>();
        // Method calls:
        COSArray result = COSArray.ofCOSIntegers(inputList);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertEquals(0, result.size());
    }

    @Test
    public void ofCOSIntegersWithNullList() throws Exception {
        // Scenario: Verifies that a NullPointerException is thrown when a null list is provided.
        // Covers branches: Branch 2
        // Setup:
        List<Integer> inputList = null;
        // Method calls:
        Executable executable = () -> COSArray.ofCOSIntegers(inputList);
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, executable);
    }
}