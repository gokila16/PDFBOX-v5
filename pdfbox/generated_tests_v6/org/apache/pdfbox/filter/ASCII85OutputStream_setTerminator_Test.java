package org.apache.pdfbox.filter;

import org.junit.jupiter.api.Test;
import java.io.OutputStream;
import java.lang.IllegalArgumentException;

class ASCII85OutputStream_setTerminator_Test {

    private ASCII85OutputStream receiver = new ASCII85OutputStream((OutputStream) null);

    @Test
    void testSetTerminatorValidCharacter() throws Exception {
        char term = 'v'; // A valid character within the range
        receiver.setTerminator(term);
        assertEquals('v', receiver.getTerminator()); // Assuming a getter method exists for verification
    }

    @Test
    void testSetTerminatorEdgeCaseLowerBound() throws Exception {
        char term = 118; // Lower bound valid character
        receiver.setTerminator(term);
        assertEquals(118, receiver.getTerminator()); // Assuming a getter method exists for verification
    }

    @Test
    void testSetTerminatorThrowsExceptionForInvalidCharacter() throws Exception {
        char term = 'z'; // Invalid character
        assertThrows(IllegalArgumentException.class, () -> receiver.setTerminator(term));
    }
}