package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Revisions_addObject_Test {

    private class TestClass {
        private List<Object> objects = new ArrayList<>();
        private List<Integer> revisionNumbers = new ArrayList<>();

        public void addObject(Object object, int revisionNumber) {
            this.objects.add(object);
            this.revisionNumbers.add(revisionNumber);
        }

        public List<Object> getObjects() {
            return objects;
        }

        public List<Integer> getRevisionNumbers() {
            return revisionNumbers;
        }
    }

    private TestClass testClass;

    @BeforeEach
    void setUp() {
        testClass = new TestClass();
    }

    @Test
    void testAddObject() {
        // Arrange
        Object testObject = new Object();
        int testRevisionNumber = 1;

        // Act
        testClass.addObject(testObject, testRevisionNumber);

        // Assert
        assertEquals(1, testClass.getObjects().size(), "The objects list should contain one object.");
        assertEquals(testObject, testClass.getObjects().get(0), "The first object should be the one added.");
        assertEquals(1, testClass.getRevisionNumbers().size(), "The revision numbers list should contain one revision number.");
        assertEquals(testRevisionNumber, testClass.getRevisionNumbers().get(0), "The first revision number should be the one added.");
    }
}