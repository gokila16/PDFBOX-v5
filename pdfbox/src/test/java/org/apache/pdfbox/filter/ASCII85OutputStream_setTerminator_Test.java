package org.apache.pdfbox.filter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;

public class ASCII85OutputStream_setTerminator_Test {

    @Test
    void setTerminatorThrowsForValueBelowLowerBound() throws Exception {
        ASCII85OutputStream receiver = new ASCII85OutputStream(new ByteArrayOutputStream());
        char term = 117;
        Assertions.assertThrows(IllegalArgumentException.class, () -> receiver.setTerminator(term));
    }

    @Test
    void setTerminatorThrowsForValueAboveUpperBound() throws Exception {
        ASCII85OutputStream receiver = new ASCII85OutputStream(new ByteArrayOutputStream());
        char term = 127;
        Assertions.assertThrows(IllegalArgumentException.class, () -> receiver.setTerminator(term));
    }

    @Test
    void setTerminatorThrowsForExcludedCharacterZ() throws Exception {
        ASCII85OutputStream receiver = new ASCII85OutputStream(new ByteArrayOutputStream());
        char term = 122; // 'z'
        Assertions.assertThrows(IllegalArgumentException.class, () -> receiver.setTerminator(term));
    }

    @Test
    void setTerminatorAcceptsLowerBoundValue() throws Exception {
        ASCII85OutputStream receiver = new ASCII85OutputStream(new ByteArrayOutputStream());
        char term = 118;
        Assertions.assertDoesNotThrow(() -> receiver.setTerminator(term));
    }

    @Test
    void setTerminatorAcceptsUpperBoundValue() throws Exception {
        ASCII85OutputStream receiver = new ASCII85OutputStream(new ByteArrayOutputStream());
        char term = 126;
        Assertions.assertDoesNotThrow(() -> receiver.setTerminator(term));
    }

    @Test
    void setTerminatorAcceptsMidRangeValue() throws Exception {
        ASCII85OutputStream receiver = new ASCII85OutputStream(new ByteArrayOutputStream());
        char term = 123;
        Assertions.assertDoesNotThrow(() -> receiver.setTerminator(term));
    }
}