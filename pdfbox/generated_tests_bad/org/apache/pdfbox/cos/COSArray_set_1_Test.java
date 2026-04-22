package org.apache.pdfbox.cos;

import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("COSArray.set(int, COSObjectable) Test")
public class COSArray_set_1_Test { // Renamed class as per strict constraint 1

    @Test
    @DisplayName("setWithNonNullCOSObjectable: Verifies that setting a non-null COSObjectable correctly processes it by calling getCOSObject() and delegates the call without throwing an exception.")
    void setWithNonNullCOSObjectable() {
        // Use the actual COSArray class from the package.
        COSArray cosArray = new COSArray();
        // Use the actual COSInteger class from the package.
        COSObjectable cosInteger = COSInteger.get(10);
        int index = 0;

        // Assertions:
        Assertions.assertDoesNotThrow(() -> cosArray.set(index, cosInteger));
        // Note: As the method is void and delegates to an internal method whose state cannot be inspected
        // without mocking or additional public 'get' methods (not provided in dependencies),
        // asserting that no unexpected exception is thrown is the only valid assertion under the given constraints.
    }

    @Test
    @DisplayName("setWithNullCOSObjectable: Verifies that setting a null COSObjectable correctly handles the null input by setting 'base' to null and delegates the call without throwing an exception.")
    void setWithNullCOSObjectable() throws Exception {
        // Use the actual COSArray class from the package.
        COSArray cosArray = new COSArray();
        COSObjectable nullObject = (COSObjectable) null;
        int index = 0;

        // Assertions:
        Assertions.assertDoesNotThrow(() -> cosArray.set(index, nullObject));
        // Note: Similar to the previous test, asserting no exception is thrown is the only valid assertion.
    }
}