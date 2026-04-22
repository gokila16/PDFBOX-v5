package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_setFlag_Test {

    @Test
    public void setFlag_setBit_initialZero() throws Exception {
        // Scenario: Sets a bit when the field's initial value is zero.
        // Covers branches: Branch 1
        // Setup: org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();
        org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();

        // Method calls: dict.setFlag(org.apache.pdfbox.cos.COSName.FF, 1, true);
        dict.setFlag(org.apache.pdfbox.cos.COSName.FF, 1, true);

        // Assertions: Assertions.assertEquals(1, dict.getInt(org.apache.pdfbox.cos.COSName.FF, 0));
        Assertions.assertEquals(1, dict.getInt(org.apache.pdfbox.cos.COSName.FF, 0));
    }

    @Test
    public void setFlag_setBit_initialBitAlreadySet() throws Exception {
        // Scenario: Sets a bit when that specific bit is already set in the field's initial value.
        // Covers branches: Branch 1
        // Setup: org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();
        //        dict.setInt(org.apache.pdfbox.cos.COSName.FF, 1);
        org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();
        dict.setInt(org.apache.pdfbox.cos.COSName.FF, 1);

        // Method calls: dict.setFlag(org.apache.pdfbox.cos.COSName.FF, 1, true);
        dict.setFlag(org.apache.pdfbox.cos.COSName.FF, 1, true);

        // Assertions: Assertions.assertEquals(1, dict.getInt(org.apache.pdfbox.cos.COSName.FF, 0));
        Assertions.assertEquals(1, dict.getInt(org.apache.pdfbox.cos.COSName.FF, 0));
    }

    @Test
    public void setFlag_setBit_initialOtherBitsSet() throws Exception {
        // Scenario: Sets a bit when other bits are set in the field's initial value, but the target bit is not.
        // Covers branches: Branch 1
        // Setup: org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();
        //        dict.setInt(org.apache.pdfbox.cos.COSName.FF, 2); // Binary 0010
        org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();
        dict.setInt(org.apache.pdfbox.cos.COSName.FF, 2);

        // Method calls: dict.setFlag(org.apache.pdfbox.cos.COSName.FF, 1, true); // Binary 0001
        dict.setFlag(org.apache.pdfbox.cos.COSName.FF, 1, true);

        // Assertions: Assertions.assertEquals(3, dict.getInt(org.apache.pdfbox.cos.COSName.FF, 0)); // Expect Binary 0011
        Assertions.assertEquals(3, dict.getInt(org.apache.pdfbox.cos.COSName.FF, 0));
    }

    @Test
    public void setFlag_clearBit_initialZero() throws Exception {
        // Scenario: Clears a bit when the field's initial value is zero.
        // Covers branches: Branch 2
        // Setup: org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();
        org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();

        // Method calls: dict.setFlag(org.apache.pdfbox.cos.COSName.FF, 1, false);
        dict.setFlag(org.apache.pdfbox.cos.COSName.FF, 1, false);

        // Assertions: Assertions.assertEquals(0, dict.getInt(org.apache.pdfbox.cos.COSName.FF, 0));
        Assertions.assertEquals(0, dict.getInt(org.apache.pdfbox.cos.COSName.FF, 0));
    }

    @Test
    public void setFlag_clearBit_initialBitSet() throws Exception {
        // Scenario: Clears a bit when that specific bit is set in the field's initial value.
        // Covers branches: Branch 2
        // Setup: org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();
        //        dict.setInt(org.apache.pdfbox.cos.COSName.FF, 1);
        org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();
        dict.setInt(org.apache.pdfbox.cos.COSName.FF, 1);

        // Method calls: dict.setFlag(org.apache.pdfbox.cos.COSName.FF, 1, false);
        dict.setFlag(org.apache.pdfbox.cos.COSName.FF, 1, false);

        // Assertions: Assertions.assertEquals(0, dict.getInt(org.apache.pdfbox.cos.COSName.FF, 0));
        Assertions.assertEquals(0, dict.getInt(org.apache.pdfbox.cos.COSName.FF, 0));
    }

    @Test
    public void setFlag_clearBit_initialOtherBitsSet() throws Exception {
        // Scenario: Clears a bit when other bits are set in the field's initial value, including the target bit.
        // Covers branches: Branch 2
        // Setup: org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();
        //        dict.setInt(org.apache.pdfbox.cos.COSName.FF, 3); // Binary 0011
        org.apache.pdfbox.cos.COSDictionary dict = new org.apache.pdfbox.cos.COSDictionary();
        dict.setInt(org.apache.pdfbox.cos.COSName.FF, 3);

        // Method calls: dict.setFlag(org.apache.pdfbox.cos.COSName.FF, 1, false); // Clear Binary 0001
        dict.setFlag(org.apache.pdfbox.cos.COSName.FF, 1, false);

        // Assertions: Assertions.assertEquals(2, dict.getInt(org.apache.pdfbox.cos.COSName.FF, 0)); // Expect Binary 0010
        Assertions.assertEquals(2, dict.getInt(org.apache.pdfbox.cos.COSName.FF, 0));
    }
}