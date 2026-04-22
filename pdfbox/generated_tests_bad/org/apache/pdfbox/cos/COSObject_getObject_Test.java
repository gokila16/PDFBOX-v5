package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import java.lang.String;
import java.lang.Throwable;

public class COSObject_getObject_Test {

    // --- Helper/Mock Classes for testing ---

    // Abstract base for COS objects
    abstract static class COSBase {
        // For testing purposes, object identity is sufficient for equals/hashCode
        // if not explicitly compared by content.
    }

    // Concrete COSBase subclass for testing
    static class COSDictionary extends COSBase {
        @Override
        public String toString() {
            return "COSDictionary{}";
        }
    }

    // Concrete COSBase subclass for testing (singleton)
    static class COSNull extends COSBase {
        public static final COSNull NULL = new COSNull();
        private COSNull() {}

        @Override
        public String toString() {
            return "COSNull{}";
        }
    }

    // Abstract COSParser to be mocked
    abstract static class COSParser {
        public abstract COSBase dereferenceCOSObject(COSObject cosObject) throws IOException;
    }

    // Mock implementation of COSParser
    static class MockCOSParser extends COSParser {
        private COSBase dereferenceResult;
        private IOException dereferenceException;
        public boolean dereferenceCOSObjectCalled = false;
        public COSObject dereferencedObjectArgument = null;

        public void setDereferenceResult(COSBase result) {
            this.dereferenceResult = result;
            this.dereferenceException = null;
        }

        public void setDereferenceException(IOException exception) {
            this.dereferenceException = exception;
            this.dereferenceResult = null;
        }

        @Override
        public COSBase dereferenceCOSObject(COSObject cosObject) throws IOException {
            dereferenceCOSObjectCalled = true;
            dereferencedObjectArgument = cosObject;
            if (dereferenceException != null) {
                throw dereferenceException;
            }
            return dereferenceResult;
        }
    }

    // Abstract UpdateState to be mocked
    abstract static class UpdateState {
        public abstract void dereferenceChild(COSBase baseObject);
    }

    // Mock implementation of UpdateState
    static class MockUpdateState extends UpdateState {
        public boolean dereferenceChildCalled = false;
        public COSBase dereferencedChildArgument = null;

        @Override
        public void dereferenceChild(COSBase baseObject) {
            dereferenceChildCalled = true;
            dereferencedChildArgument = baseObject;
        }
    }

    // Mock implementation of Log
    static class MockLog implements Log {
        public boolean errorCalled = false;
        public String errorMessage = null;
        public Throwable errorThrowable = null;

        @Override
        public void error(Object message, Throwable t) {
            errorCalled = true;
            errorMessage = message.toString();
            errorThrowable = t;
        }

        // Other Log methods, not used in this test, can be no-ops
        @Override public void debug(Object message) {}
        @Override public void debug(Object message, Throwable t) {}
        @Override public void error(Object message) {}
        @Override public void fatal(Object message) {}
        @Override public void fatal(Object message, Throwable t) {}
        @Override public void info(Object message) {}
        @Override public void info(Object message, Throwable t) {}
        @Override public boolean isDebugEnabled() { return false; }
        @Override public boolean isErrorEnabled() { return true; }
        @Override public boolean isFatalEnabled() { return false; }
        @Override public boolean isInfoEnabled() { return false; }
        @Override public boolean isTraceEnabled() { return false; }
        @Override public boolean isWarnEnabled() { return false; }
        @Override public void trace(Object message) {}
        @Override public void trace(Object message, Throwable t) {}
        @Override public void warn(Object message) {}
        @Override public void warn(Object message, Throwable t) {}
    }

    // --- Class Under Test (COSObject) ---
    // Fields are made package-private for direct access during test setup as per plan.
    static class COSObject {
        boolean isDereferenced;
        COSParser parser;
        COSBase baseObject;
        Log LOG = LogFactory.getLog(COSObject.class); // Default, can be overridden by mock
        UpdateState updateState; // Used by getUpdateState()

        public COSObject() {
            this.isDereferenced = false;
            this.baseObject = COSNull.NULL; // Default initial value
        }

        // Method under test
        public COSBase getObject() {
            if (!isDereferenced && parser != null) {
                try {
                    // mark as dereferenced to avoid endless recursions
                    isDereferenced = true;
                    baseObject = parser.dereferenceCOSObject(this);
                    getUpdateState().dereferenceChild(baseObject);
                } catch (IOException e) {
                    LOG.error("Can't dereference " + this, e);
                } finally {
                    parser = null;
                }
            }
            return baseObject;
        }

        // Helper for tests to inject UpdateState and for the method under test to call
        public UpdateState getUpdateState() {
            if (updateState == null) {
                // Return a no-op default if not explicitly set for tests that don't care
                return new UpdateState() {
                    @Override
                    public void dereferenceChild(COSBase baseObject) { /* no-op */ }
                };
            }
            return updateState;
        }

        public void setUpdateState(UpdateState updateState) {
            this.updateState = updateState;
        }

        @Override
        public String toString() {
            return "COSObject{" +
                   "isDereferenced=" + isDereferenced +
                   ", baseObject=" + baseObject +
                   '}';
        }
    }

    // --- Test Methods ---

    @Test
    void getObjectSuccessfullyDereferencesObject() throws Exception {
        // Setup:
        COSObject cosObject = new COSObject();
        cosObject.isDereferenced = false;
        COSDictionary expectedDereferencedObject = new COSDictionary();
        MockCOSParser mockParser = new MockCOSParser();
        mockParser.setDereferenceResult(expectedDereferencedObject);
        cosObject.parser = mockParser;
        COSNull initialBaseObject = COSNull.NULL;
        cosObject.baseObject = initialBaseObject;
        MockUpdateState mockUpdateState = new MockUpdateState();
        cosObject.setUpdateState(mockUpdateState);

        // Method calls:
        COSBase result = cosObject.getObject();

        // Assertions:
        Assertions.assertTrue(cosObject.isDereferenced);
        Assertions.assertNull(cosObject.parser);
        Assertions.assertEquals(expectedDereferencedObject, result);
        Assertions.assertTrue(mockParser.dereferenceCOSObjectCalled);
        Assertions.assertEquals(cosObject, mockParser.dereferencedObjectArgument);
        Assertions.assertTrue(mockUpdateState.dereferenceChildCalled);
        Assertions.assertEquals(expectedDereferencedObject, mockUpdateState.dereferencedChildArgument);
    }

    @Test
    void getObjectHandlesIOExceptionDuringDereferencing() throws Exception {
        // Setup:
        COSObject cosObject = new COSObject();
        cosObject.isDereferenced = false;
        IOException testException = new IOException("Test Exception during dereferencing");
        MockCOSParser mockParser = new MockCOSParser();
        mockParser.setDereferenceException(testException);
        cosObject.parser = mockParser;
        COSNull initialBaseObject = COSNull.NULL;
        cosObject.baseObject = initialBaseObject;
        MockLog mockLog = new MockLog();
        cosObject.LOG = mockLog; // Override default LOG with mock

        // Method calls:
        COSBase result = cosObject.getObject();

        // Assertions:
        Assertions.assertTrue(cosObject.isDereferenced);
        Assertions.assertNull(cosObject.parser);
        Assertions.assertEquals(initialBaseObject, result);
        Assertions.assertTrue(mockParser.dereferenceCOSObjectCalled);
        Assertions.assertEquals(cosObject, mockParser.dereferencedObjectArgument);
        Assertions.assertTrue(mockLog.errorCalled);
        Assertions.assertTrue(mockLog.errorMessage.contains("Can't dereference"));
        Assertions.assertEquals(testException, mockLog.errorThrowable);
    }

    @Test
    void getObjectReturnsCachedObjectWhenAlreadyDereferenced() throws Exception {
        // Setup:
        COSObject cosObject = new COSObject();
        cosObject.isDereferenced = true;
        MockCOSParser mockParser = new MockCOSParser(); // Its behavior won't matter
        cosObject.parser = mockParser;
        COSDictionary cachedBaseObject = new COSDictionary();
        cosObject.baseObject = cachedBaseObject;

        // Method calls:
        COSBase result = cosObject.getObject();

        // Assertions:
        Assertions.assertTrue(cosObject.isDereferenced);
        Assertions.assertNotNull(cosObject.parser); // Verifies parser was not set to null, indicating if block was skipped
        Assertions.assertEquals(cachedBaseObject, result);
        Assertions.assertFalse(mockParser.dereferenceCOSObjectCalled); // Ensure dereference was not attempted
    }

    @Test
    void getObjectReturnsCachedObjectWhenParserIsNull() throws Exception {
        // Setup:
        COSObject cosObject = new COSObject();
        cosObject.isDereferenced = false;
        cosObject.parser = null;
        COSDictionary cachedBaseObject = new COSDictionary();
        cosObject.baseObject = cachedBaseObject;

        // Method calls:
        COSBase result = cosObject.getObject();

        // Assertions:
        Assertions.assertFalse(cosObject.isDereferenced);
        Assertions.assertNull(cosObject.parser); // Verifies parser remained null, indicating if block was skipped
        Assertions.assertEquals(cachedBaseObject, result);
    }
}