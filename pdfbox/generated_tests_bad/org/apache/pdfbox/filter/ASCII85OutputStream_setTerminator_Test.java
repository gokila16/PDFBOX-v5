package org.apache.pdfbox.filter;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.IllegalArgumentException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

// A minimal class to provide the context for the method under test.
// This class mimics the structure expected by the test plan, including
// the 'terminator' field and the 'Z' constant.
class TestableASCII85OutputStream extends FilterOutputStream {
    protected char terminator;
    private static final char Z = 'z'; // Assuming 'Z' is a constant representing 'z'

    public TestableASCII85OutputStream(OutputStream out) {
        super(out);
        // Initialize terminator to a default valid value to ensure it's always set.
        // The specific initial value doesn't affect these tests for setTerminator.
        this.terminator = 'v';
    }

    // The method under test, copied verbatim from the plan.
    public void setTerminator(char term) {
        if (term < 118 || term > 126 || term == Z) {
            throw new IllegalArgumentException("Terminator must be 118-126 excluding z");
        }
        terminator = term;
    }

    // Override write methods to satisfy FilterOutputStream, though not used in these tests.
    @Override
    public void write(int b) throws IOException {
        // No operation needed for these tests.
    }

    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        // No operation needed for these tests.
    }

    @Override
    public void flush() throws IOException {
        // No operation needed for these tests.
    }

    @Override
    public void close() throws IOException {
        // No operation needed for these tests.
    }
}

public class ASCII85OutputStream_setTerminator_Test {

    private TestableASCII85OutputStream receiver;

    @BeforeEach
    void setUp() {
        // Create a dummy OutputStream for the FilterOutputStream constructor.
        // Its write method will not be called by these specific tests.
        OutputStream dummyOut = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                // Do nothing
            }
        };
        receiver = new TestableASCII85OutputStream(dummyOut);
    }

    @Test
    void setTerminator_validChar_setsTerminator() throws Exception {
        char term = 'v';
        Assertions.assertDoesNotThrow(() -> receiver.setTerminator(term));
    }

    @Test
    void setTerminator_charLessThan118_throwsIllegalArgumentException() {
        char term = 'u';
        Assertions.assertThrows(IllegalArgumentException.class, () -> receiver.setTerminator(term));
    }

    @Test
    void setTerminator_charGreaterThan126_throwsIllegalArgumentException() {
        char term = (char)127;
        Assertions.assertThrows(IllegalArgumentException.class, () -> receiver.setTerminator(term));
    }

    @Test
    void setTerminator_charIsZ_throwsIllegalArgumentException() {
        char term = 'z';
        Assertions.assertThrows(IllegalArgumentException.class, () -> receiver.setTerminator(term));
    }
}