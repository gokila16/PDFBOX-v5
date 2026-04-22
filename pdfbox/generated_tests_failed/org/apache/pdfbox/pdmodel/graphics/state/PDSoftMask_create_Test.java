package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.state.PDSoftMask;

public class PDSoftMask_create_Test {

    @Test
    void createWithCOSNameNone() throws Exception {
        // Scenario: Verifies that `create` returns `null` when the input `dictionary` is `COSName.NONE`.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup:
        COSBase dictionary = COSName.NONE;
        // Method calls:
        PDSoftMask result = PDSoftMask.create(dictionary);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void createWithCOSNameOther() throws Exception {
        // Scenario: Verifies that `create` returns `null` and logs a warning when the input `dictionary` is a `COSName` other than `COSName.NONE`.
        // Covers branches: Branch 1, Branch 2, Branch 4, Branch 5, Branch 6
        // Setup:
        COSName otherName = new COSName("SomeOtherName");
        COSBase dictionary = otherName;
        // Method calls:
        PDSoftMask result = PDSoftMask.create(dictionary);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void createWithCOSDictionary() throws Exception {
        // Scenario: Verifies that `create` returns a new `PDSoftMask` instance when the input `dictionary` is a `COSDictionary`.
        // Covers branches: Branch 1, Branch 7, Branch 8
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        COSBase dictionary = cosDictionary;
        // Method calls:
        PDSoftMask result = PDSoftMask.create(dictionary);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof PDSoftMask);
    }

    @Test
    void createWithOtherCOSBase() throws Exception {
        // Scenario: Verifies that `create` returns `null` and logs a warning when the input `dictionary` is a `COSBase` subclass that is neither `COSName` nor `COSDictionary` (e.g., `COSArray`).
        // Covers branches: Branch 1, Branch 7, Branch 9, Branch 10, Branch 11
        // Setup:
        COSBase dictionary = new COSArray();
        // Method calls:
        PDSoftMask result = PDSoftMask.create(dictionary);
        // Assertions:
        Assertions.assertNull(result);
    }
}