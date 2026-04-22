package org.apache.pdfbox.pdmodel.interactive.form.PDFieldTree;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.interactive.form.PDField; // Added import for PDField
import org.apache.pdfbox.pdmodel.interactive.form.FieldIterator; // Added import for FieldIterator

public class FieldIterator_next_Test {

    private Queue<PDField> queue;
    private FieldIterator receiver;

    @Test
    public void happyPathNextTest() throws Exception {
        PDField pdFieldInstance = new PDField(); // Assuming PDField has a default constructor
        queue = new ArrayDeque<>();
        queue.add(pdFieldInstance);
        receiver = new FieldIterator(queue); // Assuming FieldIterator takes a Queue<PDField> in its constructor
        PDField result = receiver.next();
        Assertions.assertEquals(pdFieldInstance, result);
    }

    @Test
    public void noSuchElementExceptionTest() throws Exception {
        queue = new ArrayDeque<>();
        receiver = new FieldIterator(queue); // Assuming FieldIterator takes a Queue<PDField> in its constructor
        Assertions.assertThrows(NoSuchElementException.class, () -> receiver.next());
    }

    @Test
    public void edgeCaseNextTest() throws Exception {
        PDField pdFieldInstance1 = new PDField(); // Assuming PDField has a default constructor
        PDField pdFieldInstance2 = new PDField(); // Assuming PDField has a default constructor
        queue = new ArrayDeque<>();
        queue.add(pdFieldInstance1);
        queue.add(pdFieldInstance2);
        receiver = new FieldIterator(queue); // Assuming FieldIterator takes a Queue<PDField> in its constructor
        PDField result1 = receiver.next();
        PDField result2 = receiver.next();
        Assertions.assertEquals(pdFieldInstance1, result1);
        Assertions.assertEquals(pdFieldInstance2, result2);
    }
}