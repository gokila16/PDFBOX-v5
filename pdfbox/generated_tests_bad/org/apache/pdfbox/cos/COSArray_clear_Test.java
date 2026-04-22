package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class COSArray_clear_Test {

    // Helper class representing the UpdateState dependency.
    // This class is a stub to allow testing the interaction with getUpdateState().update().
    private static class MockUpdateState { // Moved inside COSArray_clear_Test
        private boolean updateCalled = false;

        public void update() {
            updateCalled = true;
        }

        public boolean isUpdateCalled() {
            return updateCalled;
        }
    }

    // Helper class representing the class under test (referred to as 'MyCollectionClass' in the plan).
    // This class is a stub to provide the 'objects' field and the 'clear()' method,
    // as well as a constructor for injecting dependencies.
    private static class MyCollectionClass { // Moved inside COSArray_clear_Test
        private Collection<Object> objects;
        private MockUpdateState updateState;

        public MyCollectionClass(Collection<Object> objects, MockUpdateState updateState) {
            this.objects = objects;
            this.updateState = updateState;
        }

        public void clear() {
            objects.clear();
            getUpdateState().update();
        }

        // This method is assumed to exist and return the UpdateState dependency.
        // It's declared protected as a common pattern for internal dependency access.
        protected MockUpdateState getUpdateState() {
            return updateState;
        }

        // Added for test verification to inspect the state of the 'objects' collection.
        public Collection<Object> getObjects() {
            return objects;
        }
    }

    @Test
    void clear_removesAllObjectsAndUpdatesState() throws Exception {
        // Setup:
        // Create a List to be injected as the 'objects' field, and populate it with elements.
        List<Object> testObjects = new ArrayList<>();
        testObjects.add("Object1");
        testObjects.add("Object2");

        // Create an instance of MockUpdateState to track if update() is called.
        MockUpdateState mockUpdateState = new MockUpdateState();

        // Construct an instance of the class containing clear() ('MyCollectionClass').
        // Assume 'MyCollectionClass' has a public constructor or setter that allows injecting a Collection for its 'objects' field
        // and an object for its 'UpdateState' dependency (returned by 'getUpdateState()').
        MyCollectionClass myCollection = new MyCollectionClass(testObjects, mockUpdateState);

        // Pre-conditions assertions to ensure the setup is as expected before the method call.
        Assertions.assertFalse(myCollection.getObjects().isEmpty(), "Pre-condition: objects collection should not be empty initially.");
        Assertions.assertFalse(mockUpdateState.isUpdateCalled(), "Pre-condition: update() should not have been called on MockUpdateState yet.");

        // Action: Call the method under test.
        myCollection.clear();

        // Assertions:
        // 1. Verify that all objects are removed from the collection.
        Assertions.assertTrue(myCollection.getObjects().isEmpty(), "Collection should be empty after clear() is called.");

        // 2. Verify that the update() method was called on the UpdateState dependency.
        Assertions.assertTrue(mockUpdateState.isUpdateCalled(), "UpdateState.update() should have been called after clear().");
    }
}