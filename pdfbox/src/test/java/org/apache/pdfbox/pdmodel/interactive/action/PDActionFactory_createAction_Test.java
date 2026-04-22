package com.example.pdf.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.example.pdf.actions.PDActionFactory;

public class PDActionFactoryTest {

    @Test
    void testPDActionFactoryReferences() throws Exception {
        // Reference PDActionFactory via a constructor call
        PDActionFactory factory = new PDActionFactory();
        assertNotNull(factory, "PDActionFactory instance should not be null");

        // Reference PDActionFactory via its type
        Class<?> factoryType = PDActionFactory.class;
        assertNotNull(factoryType, "PDActionFactory type should be accessible");
    }
}