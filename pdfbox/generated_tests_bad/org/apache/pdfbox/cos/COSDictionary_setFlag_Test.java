package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_setFlag_Test {

    // TheClassUnderTest is assumed to be COSDictionary from the org.apache.pdfbox.cos package,
    // and COSName is also assumed to be an existing class in the same package.
    // Their definitions are not included here to adhere strictly to the import rules
    // and the expectation that these are existing application classes.

    @Test
    void setFlag_true_initialZero() throws Exception {
        // Scenario: Set a flag to true when the initial flags for the field are 0.
        // Covers branches: Branch 1 (true path)
        // Setup:
        COSDictionary flagsObject = new COSDictionary();
        int bitFlag = 1;
        // Method calls:
        flagsObject.setFlag(COSName.FF, bitFlag, true);
        // Assertions:
        Assertions.assertEquals(bitFlag, flagsObject.getInt(COSName.FF, 0));
    }

    @Test
    void setFlag_true_initialNonZero() throws Exception {
        // Scenario: Set a flag to true when the initial flags for the field are non-zero and the target bit is currently off.
        // Covers branches: Branch 1 (true path)
        // Setup:
        COSDictionary flagsObject = new COSDictionary();
        int initialFlags = 2; // Example: 0x02, bit 1 is set
        flagsObject.setInt(COSName.FF, initialFlags);
        int bitFlag = 1; // Example: 0x01, bit 0 is off
        // Method calls:
        flagsObject.setFlag(COSName.FF, bitFlag, true);
        // Assertions:
        Assertions.assertEquals(initialFlags | bitFlag, flagsObject.getInt(COSName.FF, 0));
    }

    @Test
    void setFlag_true_bitAlreadyOn() throws Exception {
        // Scenario: Set a flag to true when the target bit is already on.
        // Covers branches: Branch 1 (true path)
        // Setup:
        COSDictionary flagsObject = new COSDictionary();
        int bitFlag = 1; // Example: 0x01, bit 0 is set
        flagsObject.setInt(COSName.FF, bitFlag);
        // Method calls:
        flagsObject.setFlag(COSName.FF, bitFlag, true);
        // Assertions:
        Assertions.assertEquals(bitFlag, flagsObject.getInt(COSName.FF, 0));
    }

    @Test
    void setFlag_false_bitOn() throws Exception {
        // Scenario: Set a flag to false when the target bit is currently on.
        // Covers branches: Branch 1 (false path)
        // Setup:
        COSDictionary flagsObject = new COSDictionary();
        int bitFlag = 1; // Example: 0x01, bit 0 is set
        flagsObject.setInt(COSName.FF, bitFlag);
        // Method calls:
        flagsObject.setFlag(COSName.FF, bitFlag, false);
        // Assertions:
        Assertions.assertEquals(0, flagsObject.getInt(COSName.FF, 0));
    }

    @Test
    void setFlag_false_bitOff() throws Exception {
        // Scenario: Set a flag to false when the target bit is already off.
        // Covers branches: Branch 1 (false path)
        // Setup:
        COSDictionary flagsObject = new COSDictionary();
        int initialFlags = 2; // Example: 0x02, bit 1 is set
        flagsObject.setInt(COSName.FF, initialFlags);
        int bitFlag = 1; // Example: 0x01, bit 0 is off
        // Method calls:
        flagsObject.setFlag(COSName.FF, bitFlag, false);
        // Assertions:
        Assertions.assertEquals(initialFlags, flagsObject.getInt(COSName.FF, 0));
    }

    @Test
    void setFlag_false_multipleBits() throws Exception {
        // Scenario: Set a flag to false when multiple bits are set, ensuring only the target bit is cleared.
        // Covers branches: Branch 1 (false path)
        // Setup:
        COSDictionary flagsObject = new COSDictionary();
        int initialFlags = 3; // Example: 0x03, bits 0 and 1 are set
        flagsObject.setInt(COSName.FF, initialFlags);
        int bitFlag = 1; // Example: 0x01, target bit 0
        // Method calls:
        flagsObject.setFlag(COSName.FF, bitFlag, false);
        // Assertions:
        Assertions.assertEquals(initialFlags & ~bitFlag, flagsObject.getInt(COSName.FF, 0));
    }
}