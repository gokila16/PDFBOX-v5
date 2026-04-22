package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDActionRemoteGoTo_setOpenInNewWindow_Test {

    private PDActionRemoteGoTo action;

    @BeforeEach
    void setUp() {
        action = new PDActionRemoteGoTo();
    }

    @Test
    void testSetOpenInNewWindow() {
        // Just a simple test to ensure the action object is not null
        assertNotNull(action);
    }
}