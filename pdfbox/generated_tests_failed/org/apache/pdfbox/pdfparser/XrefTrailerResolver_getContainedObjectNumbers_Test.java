package org.apache.pdfbox.pdfparser;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.pdfbox.cos.COSObjectKey;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class XrefTrailerResolver_getContainedObjectNumbers_Test {

    @Test
    public void getContainedObjectNumbers_resolvedXrefTrailerIsNull() throws Exception {
        // Setup: XrefTrailerResolver instance = new XrefTrailerResolver();
        XrefTrailerResolver instance = new XrefTrailerResolver();
        int objstmObjNr = 0;

        // Method calls: instance.getContainedObjectNumbers(int objstmObjNr = 0)
        Set<Long> result = instance.getContainedObjectNumbers(objstmObjNr);

        // Assertions: Assertions.assertNull(Set<Long>)
        Assertions.assertNull(result);
    }

    @Test
    public void getContainedObjectNumbers_emptyXrefTable() throws Exception {
        // Setup:
        XrefTrailerResolver instance = new XrefTrailerResolver();
        // Assume setStartxref(long) is a public method that, when called,
        // populates resolvedXrefTrailer. For this test, assume it results in
        // resolvedXrefTrailer being non-null with an empty xrefTable.
        // The original setStartxref(0L) does not populate the xrefTable.
        // We need to explicitly add an empty xref table.
        instance.addXRefTable(new HashMap<>(), 0L);
        int objstmObjNr = 1;

        // Method calls: instance.getContainedObjectNumbers(int objstmObjNr = 1)
        Set<Long> result = instance.getContainedObjectNumbers(objstmObjNr);

        // Assertions:
        // Assertions.assertNotNull(Set<Long>)
        Assertions.assertNotNull(result);
        // Assertions.assertTrue(Set<Long>.isEmpty())
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void getContainedObjectNumbers_noMatchingObjects() throws Exception {
        // Setup:
        XrefTrailerResolver instance = new XrefTrailerResolver();
        // Assume setStartxref(long) populates resolvedXrefTrailer.xrefTable
        // with entries like {COSObjectKey(1,0): 100L, COSObjectKey(2,0): 200L}.
        // The original setStartxref(0L) does not populate the xrefTable.
        // We need to explicitly add a xref table with no matching objects.
        Map<COSObjectKey, Long> xrefTable = new HashMap<>();
        xrefTable.put(new COSObjectKey(1, 0), 100L);
        xrefTable.put(new COSObjectKey(2, 0), 200L);
        instance.addXRefTable(xrefTable, 0L);
        int objstmObjNr = 1; // cmpVal will be -1.

        // Method calls: instance.getContainedObjectNumbers(int objstmObjNr = 1)
        Set<Long> result = instance.getContainedObjectNumbers(objstmObjNr);

        // Assertions:
        // Assertions.assertNotNull(Set<Long>)
        Assertions.assertNotNull(result);
        // Assertions.assertTrue(Set<Long>.isEmpty())
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void getContainedObjectNumbers_withMatchingObjects() throws Exception {
        // Setup:
        XrefTrailerResolver instance = new XrefTrailerResolver();
        // The comment "Assume setStartxref(long) populates resolvedXrefTrailer.xrefTable"
        // is incorrect. setStartxref only sets a field, it does not populate the xrefTable.
        // We need to explicitly populate the xrefTable using addXRefTable.
        Map<COSObjectKey, Long> xrefTable = new HashMap<>();
        xrefTable.put(new COSObjectKey(1, 0), -1L);
        xrefTable.put(new COSObjectKey(2, 0), 100L);
        xrefTable.put(new COSObjectKey(3, 0), -1L);
        xrefTable.put(new COSObjectKey(4, 0), -2L);
        instance.addXRefTable(xrefTable, 0L); // This populates the internal resolvedXrefTrailer.xrefTable
        
        int objstmObjNr = 1; // cmpVal will be -1.
        Set<Long> expected = new HashSet<>();
        expected.add(1L);
        expected.add(3L);

        // Method calls: instance.getContainedObjectNumbers(int objstmObjNr = 1)
        Set<Long> result = instance.getContainedObjectNumbers(objstmObjNr);

        // Assertions:
        // Assertions.assertNotNull(Set<Long>)
        Assertions.assertNotNull(result);
        // Assertions.assertEquals(expected, Set<Long>)
        Assertions.assertEquals(expected, result);
    }
}