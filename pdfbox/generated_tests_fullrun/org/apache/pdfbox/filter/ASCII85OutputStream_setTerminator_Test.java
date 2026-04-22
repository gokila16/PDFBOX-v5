package org.apache.pdfbox.filter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.IllegalArgumentException;

public class ASCII85OutputStream_setTerminator_Test {

    // Helper method to create an instance of ASCII85OutputStream
    // without introducing new imports not specified in the plan.
    private ASCII85OutputStream createReceiver() {
        // An anonymous OutputStream implementation to satisfy the constructor
        // requirement of FilterOutputStream (and thus ASCII85OutputStream).
        // The write method is not relevant for testing setTerminator.
        OutputStream dummyOut = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                // Do nothing
            }
        };
        return new ASCII85OutputStream(dummyOut);
    }

    @Test
    public void setTerminator_termLessThan118_throwsIllegalArgumentException() {
        // Setup:
        ASCII85OutputStream receiver = createReceiver();
        char term = 'a'; // ASCII 97

        // Method calls & Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> receiver.setTerminator(term));
    }

    @Test
    public void setTerminator_termGreaterThan126_throwsIllegalArgumentException() {
        // Setup:
        ASCII85OutputStream receiver = createReceiver();
        // The original value '{' (ASCII 123) is not greater than 126,
        // causing the IllegalArgumentException not to be thrown.
        // Changing to a value explicitly greater than 126 (e.g., 127).
        char term = (char) 127; // ASCII 127, which is > 126

        // Method calls & Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> receiver.setTerminator(term));
    }

    @Test
    public void setTerminator_termIsZ_throwsIllegalArgumentException() {
        // Setup:
        ASCII85OutputStream receiver = createReceiver();
        // Assuming Z is 'z' (ASCII 122) based on the plan's comment.
        char term = 'z'; // ASCII 122

        // Method calls & Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> receiver.setTerminator(term));
    }

    @Test
    public void setTerminator_validTerm_setsTerminator() throws Exception {
        // Setup:
        ASCII85OutputStream receiver = createReceiver();
        char term = 'v'; // ASCII 118, a valid character (within 118-126, not 'z').

        // Method calls:
        receiver.setTerminator(term);

        // Assertions:
        // As per Rule 5 and the plan's comment, private fields cannot be accessed.
        // The test passes if no exception is thrown, implicitly verifying the
        // successful execution of the method for a valid input.
    }
}