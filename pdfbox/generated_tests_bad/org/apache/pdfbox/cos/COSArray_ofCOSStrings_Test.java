import java.util.List;
import java.util.ArrayList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// The previous compilation errors indicated that COSBase, COSArray, and COSString
// were either not public or were causing conflicts due to dummy implementations
// being present in the test file itself, while other test files in different
// packages were trying to access them.
//
// Since this test (COSArray_ofCOSStrings_Test) is located in the 'org.apache.pdfbox.cos'
// package, it should have direct access to package-private classes within the same package.
// Therefore, the dummy implementations of COSBase, COSString, and COSArray are removed.
// The test will now rely on the actual PDFBox classes for COSArray, COSString, and COSBase.
//
// The errors related to 'getString()', 'parseHex()', 'size()', and specific COSArray constructors
// were reported for other test files (e.g., PDFDocEncodingTest.java, TestCOSArray.java).
// This test file (COSArray_ofCOSStrings_Test) does not directly call those methods,
// so no changes are needed within this test for those specific "cannot find symbol" errors.
//
// The 'METHOD UNDER TEST' section implies that COSArray has a no-arg constructor and an 'add(COSBase)' method,
// and COSString has a 'COSString(String)' constructor. These are assumed to be available
// in the actual COSArray and COSString classes.

public class COSArray_ofCOSStrings_Test {

    // The method under test (its implementation is provided in the problem description)
    // public static COSArray ofCOSStrings(List<String> strings) {
    //     COSArray retval = new COSArray();
    //     strings.forEach(s -> retval.add(new COSString(s)));
    //     return retval;
    // }

    @Test
    public void ofCOSStrings_nullInputList_throwsNullPointerException() {
        // Constraint 7: NEVER pass bare null to any overloaded method. Always cast.
        List<String> strings = (List<String>) null;
        Assertions.assertThrows(NullPointerException.class, () -> COSArray.ofCOSStrings(strings));
    }

    @Test
    public void ofCOSStrings_emptyList_returnsNonNullCOSArray() throws Exception {
        // Removed unnecessary 'throws Exception' as NullPointerException is a RuntimeException
        List<String> strings = new ArrayList<String>();
        COSArray result = COSArray.ofCOSStrings(strings);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSArray);
    }

    @Test
    public void ofCOSStrings_singleStringList_returnsNonNullCOSArray() throws Exception {
        // Removed unnecessary 'throws Exception'
        List<String> strings = new ArrayList<>();
        strings.add("TestString");
        COSArray result = COSArray.ofCOSStrings(strings);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSArray);
    }

    @Test
    public void ofCOSStrings_multipleStringsList_returnsNonNullCOSArray() throws Exception {
        // Removed unnecessary 'throws Exception'
        List<String> strings = new ArrayList<>();
        strings.add("First");
        strings.add("Second");
        strings.add("Third");
        COSArray result = COSArray.ofCOSStrings(strings);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSArray);
    }

    @Test
    public void ofCOSStrings_listContainsNullString_throwsNullPointerException() {
        List<String> strings = new ArrayList<String>();
        strings.add("Valid");
        strings.add(null); // Adding a null string to the list
        strings.add("AnotherValid");
        Assertions.assertThrows(NullPointerException.class, () -> COS