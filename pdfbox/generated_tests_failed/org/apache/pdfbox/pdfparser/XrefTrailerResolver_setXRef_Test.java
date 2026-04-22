package org.apache.pdfbox.pdfparser;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSObjectKey;
import java.util.Map;

public class XrefTrailerResolver_setXRef_Test {

    // The original comment about COSDictionary.xrefTable was based on a misunderstanding.
    // The XrefTrailerResolver class itself maintains an internal xrefTable,
    // which is modified by the setXRef method.
    // The method under test, as described in the prompt, incorrectly refers to curXrefTrailerObj.xrefTable.
    // To make the test compile and function correctly with the actual XrefTrailerResolver,
    // we assume the method under test modifies the resolver's internal xrefTable,
    // which can be accessed via instance.getXrefTable().

    @Test
    public void setXRefWhenCurXrefTrailerObjIsNull() throws Exception {
        // Setup
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSObjectKey objKey = new COSObjectKey(1L, 0);
        long offset = 100L;

        // Method calls
        instance.setXRef(objKey, offset);

        // Assertions
        // The method returns void and does not throw an exception in this path.
        // This test primarily ensures the early return path is taken without error.
        // We can assert that the internal xrefTable remains empty.
        Map<COSObjectKey, Long> xrefTable = instance.getXrefTable();
        Assertions.assertNotNull(xrefTable);
        Assertions.assertTrue(xrefTable.isEmpty());
    }

    @Test
    public void setXRefWhenKeyDoesNotExist() throws Exception {
        // Setup
        XrefTrailerResolver instance = new XrefTrailerResolver();
        // The COSDictionary is passed to setStartxref, but the xrefTable modified by setXRef
        // is internal to the XrefTrailerResolver instance, not the COSDictionary.
        COSDictionary trailer = new COSDictionary();
        instance.setStartxref(trailer); // This sets the internal curXrefTrailerObj, allowing setXRef to proceed.
        COSObjectKey objKey = new COSObjectKey(1L, 0);
        long offset = 100L;

        // Method calls
        instance.setXRef(objKey, offset);

        // Assertions
        // Retrieve the internal xrefTable from the XrefTrailerResolver instance.
        Map<COSObjectKey, Long> xrefTable = instance.getXrefTable();
        Assertions.assertNotNull(xrefTable);
        Assertions.assertTrue(xrefTable.containsKey(objKey));
        Assertions.assertEquals(offset, xrefTable.get(objKey));
        Assertions.assertEquals(1, xrefTable.size());
    }

    @Test
    public void setXRefWhenKeyAlreadyExists() throws Exception {
        // Setup
        XrefTrailerResolver instance = new XrefTrailerResolver();
        // The COSDictionary is passed to setStartxref, but the xrefTable modified by setXRef
        // is internal to the XrefTrailerResolver instance, not the COSDictionary.
        COSDictionary trailer = new COSDictionary();
        instance.setStartxref(trailer); // This sets the internal curXrefTrailerObj.

        COSObjectKey objKey = new COSObjectKey(1L, 0);
        long initialOffset = 50L;

        // To simulate the key already existing, we first add it to the resolver's internal xrefTable
        // by calling setXRef once.
        instance.setXRef(objKey, initialOffset);

        long newOffset = 100L;

        // Method calls - call setXRef again with a different offset for the same key
        instance.setXRef(objKey, newOffset);

        // Assertions
        // Retrieve the internal xrefTable from the XrefTrailerResolver instance.
        Map<COSObjectKey, Long> xrefTable = instance.getXrefTable();
        Assertions.assertNotNull(xrefTable);
        Assertions.assertTrue(xrefTable.containsKey(objKey));
        // According to the method's logic (if (!xrefTable.containsKey(objKey))),
        // the value should NOT be overwritten if the key already exists.
        Assertions.assertEquals(initialOffset, xrefTable.get(objKey)); // Value should remain initialOffset
        Assertions.assertEquals(1, xrefTable.size());
    }
}