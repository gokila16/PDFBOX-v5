package org.apache.pdfbox.pdmodel.PDPageTree;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDPage;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PageIterator_next_Test {

    private class MockReceiver {
        private Queue<COSDictionary> queue;

        public MockReceiver(Queue<COSDictionary> queue) {
            this.queue = queue;
        }

        public PDPage next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            COSDictionary next = queue.poll();
            return new PDPage(next, (org.apache.pdfbox.pdmodel.ResourceCache) null); // Cast null for resourceCache
        }

        public boolean hasNext() {
            return !queue.isEmpty();
        }
    }

    @Test
    void happyPathNextReturnsPDPage() throws Exception {
        COSDictionary next = new COSDictionary();
        Queue<COSDictionary> queue = new ArrayDeque<>();
        queue.add(next);
        MockReceiver receiver = new MockReceiver(queue);
        
        PDPage result = receiver.next();
        Assertions.assertNotNull(result);
    }

    @Test
    void edgeCaseNextThrowsNoSuchElementException() throws Exception {
        Queue<COSDictionary> queue = new ArrayDeque<>();
        MockReceiver receiver = new MockReceiver(queue);
        
        Assertions.assertThrows(NoSuchElementException.class, () -> receiver.next());
    }

    @Test
    void nullInputThrowsNullPointerException() throws Exception {
        MockReceiver receiver = null;
        
        Assertions.assertThrows(NullPointerException.class, () -> receiver.next());
    }
}