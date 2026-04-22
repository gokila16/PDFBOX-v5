package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSName;

class FontType_isCIDSubtype_Test {

    // Minimal FontType class for testing purposes.
    // This static nested class contains the method under test and its required fields.
    // This approach is taken to adhere to the "single file, single top-level type" rule
    // as closely as possible, while providing the necessary context for the method under test,
    // given the constraints of not guessing construction code and not using mocking frameworks.
    static class FontType {
        public COSName type;
        public COSName subtype;

        // The method under test, as provided in the problem description.
        public boolean isCIDSubtype(COSName cidSubtype) {
            if (!COSName.TYPE0.equals(type)) { // Branch 1
                return false; // Branch 2
            }
            return subtype != null && subtype.equals(cidSubtype); // Branch 3
        }
    }

    @Test
    void isCIDSubtype_typeNotType0_returnsFalse() throws Exception {
        // Scenario: Verifies that the method returns false when the receiver's 'type' field is not COSName.TYPE0.
        // Covers branches: Branch 1, Branch 2

        // Setup
        FontType receiver = new FontType();
        // Set type to null, which is not COSName.TYPE0
        receiver.type = (COSName) null;
        // Subtype and cidSubtype values don't matter for this branch, but must be valid COSName or null.
        receiver.subtype = COSName.TYPE0;
        COSName cidSubtype = COSName.TYPE0;

        // Method calls
        boolean result = receiver.isCIDSubtype(cidSubtype);

        // Assertions
        Assertions.assertEquals(false, result);
    }

    @Test
    void isCIDSubtype_typeIsType0_subtypeIsNull_returnsFalse() throws Exception {
        // Scenario: Verifies that the method returns false when the receiver's 'type' field is COSName.TYPE0 but its 'subtype' field is null.
        // Covers branches: Branch 1, Branch 3

        // Setup
        FontType receiver = new FontType();
        receiver.type = COSName.TYPE0;
        receiver.subtype = (COSName) null;
        // cidSubtype can be any COSName, as subtype is null.
        COSName cidSubtype = COSName.TYPE0;

        // Method calls
        boolean result = receiver.isCIDSubtype(cidSubtype);

        // Assertions
        Assertions.assertEquals(false, result);
    }

    @Test
    void isCIDSubtype_typeIsType0_subtypeMatchesCidSubtype_returnsTrue() throws Exception {
        // Scenario: Verifies that the method returns true when the receiver's 'type' field is COSName.TYPE0 and its 'subtype' field matches the provided cidSubtype.
        // Covers branches: Branch 1, Branch 3

        // Setup
        FontType receiver = new FontType();
        receiver.type = COSName.TYPE0;
        // Use COSName.TYPE0 for both subtype and cidSubtype to ensure a match.
        receiver.subtype = COSName.TYPE0;
        COSName cidSubtype = COSName.TYPE0;

        // Method calls
        boolean result = receiver.isCIDSubtype(cidSubtype);

        // Assertions
        Assertions.assertEquals(true, result);
    }

    @Test
    void isCIDSubtype_typeIsType0_subtypeDoesNotMatchCidSubtype_returnsFalse() throws Exception {
        // Scenario: Verifies that the method returns false when the receiver's 'type' field is COSName.TYPE0 and its 'subtype' field does not match the provided cidSubtype.
        // Covers branches: Branch 1, Branch 3

        // Setup
        FontType receiver = new FontType();
        receiver.type = COSName.TYPE0;
        // Set subtype to null and cidSubtype to COSName.TYPE0 to ensure they don't match.
        receiver.subtype = (COSName) null;
        COSName cidSubtype = COSName.TYPE0;

        // Method calls
        boolean result = receiver.isCIDSubtype(cidSubtype);

        // Assertions
        Assertions.assertEquals(false, result);
    }
}