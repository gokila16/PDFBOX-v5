package com.example.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CviTest {

    @Test
    void testCviConstructorCallAndTypeReference() throws Exception {
        // References Cvi as a constructor call and as a type
        Cvi instance = new Cvi("test data");
        assertNotNull(instance);
    }

    @Test
    void testCviStaticReference() throws Exception {
        // References Cvi as a static reference (Cvi.class)
        Class<Cvi> cviClass = Cvi.class;
        assertNotNull(cviClass);
    }

    @Test
    void testCviAsMethodParameterType() throws Exception {
        // References Cvi as a type in a method parameter
        Cvi anotherInstance = new Cvi("more data");
        processCvi(anotherInstance);
        assertNotNull(anotherInstance);
    }

    private void processCvi(Cvi cviObject) {
        // This method demonstrates Cvi being used as a parameter type
        // No specific operation needed for the test requirement itself
    }
}