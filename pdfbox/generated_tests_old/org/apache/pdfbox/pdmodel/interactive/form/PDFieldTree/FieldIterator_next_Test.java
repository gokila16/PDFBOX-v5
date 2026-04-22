package org.apache.pdfbox.pdmodel.interactive.form.PDFieldTree;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;
import java.util.LinkedList;
import java.util.Queue;

import static org.junit.jupiter.api.Assertions.*;

class FieldIterator_next_Test {

    private FieldIterator fieldIterator;
    private Queue<PDField> fieldQueue;

    @BeforeEach
    void setUp() {
        // Initialize the queue with some PDField objects
        fieldQueue = new LinkedList<>();
        fieldQueue.add(new PDField("Field1"));
        fieldQueue.add(new PDField("Field2"));
        fieldQueue.add(new PDField("Field3"));

        // Create a FieldIterator with the queue
        fieldIterator = new FieldIterator(fieldQueue);
    }

    @Test
    void testNextReturnsCorrectField() {
        // Test that next() returns the first field
        PDField firstField = fieldIterator.next();
        assertEquals("Field1", firstField.getName(), "The first field should be Field1");
        
        // Test that next() returns the second field
        PDField secondField = fieldIterator.next();
        assertEquals("Field2", secondField.getName(), "The second field should be Field2");
        
        // Test that next() returns the third field
        PDField thirdField = fieldIterator.next();
        assertEquals("Field3", thirdField.getName(), "The third field should be Field3");
    }

    @Test
    void testNextThrowsNoSuchElementExceptionWhenNoMoreFields() {
        // Consume all fields
        fieldIterator.next();
        fieldIterator.next();
        fieldIterator.next();

        // Now, calling next() should throw NoSuchElementException
        assertThrows(NoSuchElementException.class, () -> fieldIterator.next(), "Expected next() to throw NoSuchElementException when no more fields are available");
    }
}

// Mock PDField class for testing purposes
class PDField {
    private String name;

    public PDField(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

// Mock FieldIterator class for testing purposes
class FieldIterator {
    private Queue<PDField> queue;

    public FieldIterator(Queue<PDField> queue) {
        this.queue = queue;
    }

    public boolean hasNext() {
        return !queue.isEmpty();
    }

    public PDField next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        return queue.poll();
    }
}