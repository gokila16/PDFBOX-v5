package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Revisions_addObject_Test {

    @Test
    public void addObject_happyPath() throws Exception {
        Revisions instance = new Revisions(); 
        Object object = new Object(); // Replace T with Object for compilation
        int revisionNumber = 0;
        instance.addObject(object, revisionNumber);
        List<Object> objects = instance.getObjects(); // Store the result in a variable
        List<Integer> revisionNumbers = instance.getRevisionNumbers(); // Store the result in a variable
        Assertions.assertTrue(objects.contains(object), "Object should be added to the list.");
        Assertions.assertTrue(revisionNumbers.contains(revisionNumber), "Revision number should be added to the list.");
    }

    @Test
    public void addObject_edgeCase() throws Exception {
        Revisions instance = new Revisions();
        int revisionNumber = 0;
        Assertions.assertThrows(NullPointerException.class, () -> instance.addObject(null, revisionNumber));
    }

    @Test
    public void addObject_multipleAdditions() throws Exception {
        Revisions instance = new Revisions(); 
        Object object1 = new Object(); // Replace T with Object for compilation
        Object object2 = new Object(); // Replace T with Object for compilation
        int revisionNumber1 = 1;
        int revisionNumber2 = 2;
        instance.addObject(object1, revisionNumber1);
        instance.addObject(object2, revisionNumber2);
        List<Object> objects = instance.getObjects(); // Store the result in a variable
        List<Integer> revisionNumbers = instance.getRevisionNumbers(); // Store the result in a variable
        Assertions.assertTrue(objects.contains(object1), "First object should be added to the list.");
        Assertions.assertTrue(objects.contains(object2), "Second object should be added to the list.");
        Assertions.assertTrue(revisionNumbers.contains(revisionNumber1), "First revision number should be added to the list.");
        Assertions.assertTrue(revisionNumbers.contains(revisionNumber2), "Second revision number should be added to the list.");
    }
}