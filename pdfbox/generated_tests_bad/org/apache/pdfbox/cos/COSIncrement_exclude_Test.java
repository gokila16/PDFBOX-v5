import java.util.Arrays;
import java.util.Set;
import java.util.HashSet;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// Minimal COSBase class for compilation purposes, as it's used in the test plan.
// In a real project, this would be an existing class from the PDFBox library.
class COSBase {
    // Default equals() and hashCode() from Object are sufficient for these tests
    // as we are primarily testing Set behavior with distinct object references
    // or explicit nulls.
}

// Minimal COSIncrement class for compilation purposes, as it's the class under test.
// The exclude method implementation is provided in the test plan.
class COSIncrement {
    private final Set<COSBase> excluded = new HashSet<>();

    public COSIncrement exclude(COSBase... base) {
        if (base != null) {
            excluded.addAll(Arrays.asList(base));
        }
        return this;
    }

    public Set<COSBase> getExcluded() {
        return excluded;
    }
}

public class COSIncrement_exclude_Test {

    @Test
    void exclude_withMultipleNonNullCOSBaseObjects() throws Exception {
        // Setup:
        COSIncrement cosIncrement = new COSIncrement();
        COSBase cosBase1 = new COSBase();
        COSBase cosBase2 = new COSBase();

        // Method calls:
        COSIncrement result = cosIncrement.exclude(cosBase1, cosBase2);

        // Assertions:
        Assertions.assertEquals(2, cosIncrement.getExcluded().size());
        Assertions.assertTrue(cosIncrement.getExcluded().contains(cosBase1));
        Assertions.assertTrue(cosIncrement.getExcluded().contains(cosBase2));
        Assertions.assertSame(cosIncrement, result);
    }

    @Test
    void exclude_withSingleNonNullCOSBaseObject() throws Exception {
        // Setup:
        COSIncrement cosIncrement = new COSIncrement();
        COSBase cosBase1 = new COSBase();

        // Method calls:
        COSIncrement result = cosIncrement.exclude(cosBase1);

        // Assertions:
        Assertions.assertEquals(1, cosIncrement.getExcluded().size());
        Assertions.assertTrue(cosIncrement.getExcluded().contains(cosBase1));
        Assertions.assertSame(cosIncrement, result);
    }

    @Test
    void exclude_withNullVarargsArray() throws Exception {
        // Setup:
        COSIncrement cosIncrement = new COSIncrement();

        // Method calls:
        COSIncrement result = cosIncrement.exclude((COSBase[]) null);

        // Assertions:
        Assertions.assertTrue(cosIncrement.getExcluded().isEmpty());
        Assertions.assertSame(cosIncrement, result);
    }

    @Test
    void exclude_withEmptyVarargsArray() throws Exception {
        // Setup:
        COSIncrement cosIncrement = new COSIncrement();

        // Method calls:
        COSIncrement result = cosIncrement.exclude();

        // Assertions:
        Assertions.assertTrue(cosIncrement.getExcluded().isEmpty());
        Assertions.assertSame(cosIncrement, result);
    }

    @Test
    void exclude_withVarargsArrayContainingNullElements() throws Exception {
        // Setup:
        COSIncrement cosIncrement = new COSIncrement();
        COSBase cosBase1 = new COSBase();
        COSBase cosBase2 = new COSBase();

        // Method calls:
        COSIncrement result = cosIncrement.exclude(cosBase1, (COSBase) null, cosBase2);

        // Assertions:
        Assertions.assertEquals(3, cosIncrement.getExcluded().size());
        Assertions.assertTrue(cosIncrement.getExcluded().contains(cosBase1));
        Assertions.assertTrue(cosIncrement.getExcluded().contains(cosBase2));
        Assertions.assertTrue(cosIncrement.getExcluded().contains(null));
        Assertions.assertSame(cosIncrement, result);
    }

    @Test
    void exclude_withDuplicateCOSBaseObjects() throws Exception {
        // Setup:
        COSIncrement cosIncrement = new COSIncrement();
        COSBase cosBase1 = new COSBase();

        // Method calls:
        COSIncrement result = cosIncrement.exclude(cosBase1, cosBase1);

        // Assertions:
        Assertions.assertEquals(1, cosIncrement.getExcluded().size());
        Assertions.assertTrue(cosIncrement.getExcluded().contains(cosBase1));
        Assertions.assertSame(cosIncrement, result);
    }

    @Test
    void exclude_chainingMethodCalls() throws Exception {
        // Setup:
        COSIncrement cosIncrement = new COSIncrement();
        COSBase cosBase1 = new COSBase();
        COSBase cosBase2 = new COSBase();

        // Method calls:
        COSIncrement result = cosIncrement.exclude(cosBase1).exclude(cosBase2);

        // Assertions:
        Assertions.assertEquals(2, cosIncrement.getExcluded().size());
        Assertions.assertTrue(cosIncrement.getExcluded().contains(cosBase1));
        Assertions.assertTrue(cosIncrement.getExcluded().contains(cosBase2));
        Assertions.assertSame(cosIncrement, result);
    }
}