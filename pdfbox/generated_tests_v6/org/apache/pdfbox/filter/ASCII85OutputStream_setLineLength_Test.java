package org.apache.pdfbox.filter;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ASCII85OutputStream_setLineLength_Test {

    private ASCII85OutputStream receiver;

    @BeforeEach
    void setUp() {
        receiver = new ASCII85OutputStream(new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                // No implementation needed for this test
            }
        });
    }

    @Test
    void testSetLineLengthHappyPath() throws Exception {
        int l = 100;
        receiver.setLineLength(l);
        assertEquals(100, receiver.maxline);
    }

    @Test
    void testSetLineLengthEdgeCase() throws Exception {
        int l = 50;
        receiver.setLineLength(l);
        assertEquals(50, receiver.lineBreak);
    }

    @Test
    void testSetLineLengthNullInput() throws Exception {
        int l = -1;
        assertThrows(IllegalArgumentException.class, () -> receiver.setLineLength(l));
    }
}