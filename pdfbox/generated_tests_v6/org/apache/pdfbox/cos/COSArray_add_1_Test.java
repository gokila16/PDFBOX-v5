package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class COSArray_add_1_Test { // Corrected class name as per constraint 1

    /**
     * Helper class for creating a concrete COSBase instance without requiring additional imports.
     * COSBase has a protected constructor and no abstract methods, allowing it to be extended
     * within the same package (org.apache.pdfbox.cos).
     */
    private static class DummyCOSBase extends org.apache.pdfbox.cos.COSBase { // Fully qualified COSBase
        // No additional implementation needed for testing purposes,
        // as the add method only cares that it's a COSBase instance.
    }

    /**
     * Helper method to create a COSObjectable instance that returns a DummyCOSBase.
     * This fulfills the TODO_create_COSObjectable() requirement from the test plan.
     *
     * @return a new COSObjectable instance
     */
    private COSObjectable createDummyCOSObjectable() {
        return new COSObjectable() {
            @Override
            public org.apache.pdfbox.cos.COSBase getCOSObject() { // Fully qualified COSBase
                return new DummyCOSBase();
            }
        };
    }

    @Test
    void addValidCOSObjectableIncreasesSize() throws Exception {
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.pdmodel.common.COSObjectable cosObjectable = createDummyCOSObjectable();
        cosArray.add(cosObjectable);
        org.junit.jupiter.api.Assertions.assertEquals(1, cosArray.size());
    }

    @Test
    void addNullCOSObjectableAddsNullEntry() throws Exception {
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.pdmodel.common.COSObjectable nullObjectable = (org.apache.pdfbox.pdmodel.common.COSObjectable) null;
        cosArray.add(nullObjectable);
        org.junit.jupiter.api.Assertions.assertEquals(1, cosArray.size()); // Corrected line 49
    }
}