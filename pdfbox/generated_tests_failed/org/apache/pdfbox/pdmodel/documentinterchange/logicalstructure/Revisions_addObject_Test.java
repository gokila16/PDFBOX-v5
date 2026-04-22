package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.List;
import java.util.ArrayList;

class Revisions_addObject_Test {

    @Test
    void addObjectSuccessfullyAddsObjectAndRevision() throws Exception {
        // Setup
        Revisions instance = new Revisions();
        // Assuming 'T' resolves to 'Object' due to raw type usage of Revisions.
        Object object = new Object();
        int revisionNumber = 0;

        // Method calls
        instance.addObject(object, revisionNumber);

        // Assertions
        List<Object> objects = instance.getObjects();
        List<Integer> revisionNumbers = instance.getRevisionNumbers();
        Assertions.assertNotNull(objects);
        Assertions.assertFalse(objects.isEmpty());
        Assertions.assertEquals(1, objects.size());
        Assertions.assertSame(object, objects.get(0));
        Assertions.assertNotNull(revisionNumbers);
        Assertions.assertFalse(revisionNumbers.isEmpty());
        Assertions.assertEquals(1, revisionNumbers.size());
        Assertions.assertEquals(revisionNumber, revisionNumbers.get(0));
    }
}