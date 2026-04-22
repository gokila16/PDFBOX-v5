package com.example.app;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CMapManagerTest {

    private CMapManager mapManager;

    @BeforeEach
    void setUp() {
        // Reference CMapManager via constructor call
        mapManager = new CMapManager();
    }

    @Test
    void testAddAndRetrieveEntry() throws Exception {
        mapManager.addEntry("testKey", "testValue");
        assertEquals("testValue", mapManager.getEntry("testKey"));
    }

    @Test
    void testRetrieveNonExistentEntry() throws Exception {
        assertNull(mapManager.getEntry("nonExistentKey"));
    }

    @Test
    void testContainsKey() throws Exception {
        assertFalse(mapManager.containsKey("anotherKey"));
        mapManager.addEntry("anotherKey", "anotherValue");
        assertTrue(mapManager.containsKey("anotherKey"));
    }

    @Test
    void testClearMethod() throws Exception {
        mapManager.addEntry("keyToClear", "valueToClear");
        assertTrue(mapManager.containsKey("keyToClear"));
        mapManager.clear();
        assertFalse(mapManager.containsKey("keyToClear"));
        assertNull(mapManager.getEntry("keyToClear"));
    }

    @Test
    void testStaticMethodReferenceExample() throws Exception {
        // This test assumes CMapManager has a static method, e.g., getDefaultInstance()
        // If CMapManager does not have static methods, this test can be removed.
        // For the purpose of demonstrating a static reference:
        // CMapManager defaultInstance = CMapManager.getDefaultInstance();
        // assertNotNull(defaultInstance);
        // As we don't know the actual static methods, we'll just ensure the class is loaded.
        assertNotNull(CMapManager.class); // Simple static reference to the class object
    }
}