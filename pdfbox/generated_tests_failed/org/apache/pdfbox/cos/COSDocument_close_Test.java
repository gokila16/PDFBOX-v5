package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessStreamCache;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDocument_close_Test {

    // Note: The COSDocument class and its dependencies (COSBase, COSObject, COSStream,
    // RandomAccessStreamCache, RandomAccessRead) are assumed to be available in the
    // org.apache.pdfbox.cos and org.apache.pdfbox.io packages, and their public
    // APIs are used as implied by the test plan.
    // Anonymous inner classes are used to create mock implementations for specific
    // behaviors (e.g., throwing exceptions) as allowed by the hard rules.

    @Test
    void closeAlreadyClosedDocument() throws Exception {
        // Scenario: Verifies that calling close() on an already closed document returns immediately without errors.
        // Covers branches: Branch 1 (taken)
        // Setup:
        COSDocument document = new COSDocument();
        try {
            document.close();
        } catch (IOException e) {
            Assertions.fail("Initial close should not throw an exception for an empty document.", e);
        }
        // Method calls:
        Assertions.assertDoesNotThrow(() -> document.close());
        // Assertions:
        Assertions.assertTrue(document.isClosed());
    }

    @Test
    void closeEmptyDocument() throws Exception {
        // Scenario: Verifies that closing a document with no objects, streams, or stream cache completes successfully.
        // Covers branches: Branch 1 (not taken), Branch 2 (not taken), Branch 6 (not taken), Branch 8 (not taken), Branch 10 (not taken)
        // Setup:
        COSDocument document = new COSDocument();
        // Method calls:
        Assertions.assertDoesNotThrow(() -> document.close());
        // Assertions:
        Assertions.assertTrue(document.isClosed());
    }

    @Test
    void closeDocumentWithNonStreamCOSObjects() throws Exception {
        // Scenario: Verifies that closing a document with COSObjects that are not COSStreams completes successfully.
        // Covers branches: Branch 1 (not taken), Branch 2 (taken), Branch 3 (taken), Branch 4 (not taken), Branch 6 (not taken), Branch 8 (not taken), Branch 10 (not taken)
        // Setup:
        COSDocument document = new COSDocument();
        COSBase nonStreamBase = new COSBase() {
            @Override
            public void accept(org.apache.pdfbox.cos.ICOSVisitor visitor) throws IOException { /* do nothing */ }
            @Override
            public String toTextString() {
                return "";
            }
        };
        COSObject nonStreamObject = new COSObject(nonStreamBase);
        document.addObject(nonStreamObject);
        // Method calls:
        Assertions.assertDoesNotThrow(() -> document.close());
        // Assertions:
        Assertions.assertTrue(document.isClosed());
    }

    @Test
    void closeDocumentWithNullCOSObjectInObjectPool() throws Exception {
        // Scenario: Verifies that closing a document with a COSObject whose underlying object is null (after setToNull) is handled correctly.
        // Covers branches: Branch 1 (not taken), Branch 2 (taken), Branch 3 (not taken), Branch 6 (not taken), Branch 8 (not taken), Branch 10 (not taken)
        // Setup:
        COSDocument document = new COSDocument();
        COSBase someBase = new COSBase() {
            @Override
            public void accept(org.apache.pdfbox.cos.ICOSVisitor visitor) throws IOException { /* do nothing */ }
            @Override
            public String toTextString() {
                return "";
            }
        };
        COSObject objectWithNullBase = new COSObject(someBase);
        objectWithNullBase.setToNull();
        document.addObject(objectWithNullBase);
        // Method calls:
        Assertions.assertDoesNotThrow(() -> document.close());
        // Assertions:
        Assertions.assertTrue(document.isClosed());
    }

    @Test
    void closeDocumentWithCOSStreamInObjectPool() throws Exception {
        // Scenario: Verifies that a COSStream within the objectPool is closed successfully.
        // Covers branches: Branch 1 (not taken), Branch 2 (taken), Branch 3 (taken), Branch 4 (taken), Branch 5 (not taken), Branch 6 (not taken), Branch 8 (not taken), Branch 10 (not taken)
        // Setup:
        COSDocument document = new COSDocument();
        COSStream mockStream = new COSStream(document);
        COSObject streamObject = new COSObject(mockStream);
        document.addObject(streamObject);
        // Method calls:
        Assertions.assertDoesNotThrow(() -> document.close());
        // Assertions:
        Assertions.assertTrue(document.isClosed());
    }

    @Test
    void closeDocumentWithCOSStreamInObjectPoolThrowsException() throws Exception {
        // Scenario: Verifies that an IOException thrown by a COSStream in the objectPool is rethrown by the document's close method.
        // Covers branches: Branch 1 (not taken), Branch 2 (taken), Branch 3 (taken), Branch 4 (taken), Branch 5 (taken), Branch 6 (not taken), Branch 8 (not taken), Branch 10 (taken)
        // Setup:
        COSDocument document = new COSDocument();
        COSStream throwingStream = new COSStream(document) {
            @Override
            public void close() throws IOException {
                throw new IOException("Test exception from COSStream in objectPool");
            }
        };
        COSObject streamObject = new COSObject(throwingStream);
        document.addObject(streamObject);
        // Method calls:
        IOException thrown = Assertions.assertThrows(IOException.class, () -> document.close());
        // Assertions:
        Assertions.assertEquals("Test exception from COSStream in objectPool", thrown.getMessage());
        Assertions.assertTrue(document.isClosed());
    }

    @Test
    void closeDocumentWithStreamsList() throws Exception {
        // Scenario: Verifies that COSStreams in the 'streams' list are closed successfully.
        // Covers branches: Branch 1 (not taken), Branch 2 (not taken), Branch 6 (taken), Branch 7 (not taken), Branch 8 (not taken), Branch 10 (not taken)
        // Setup:
        COSDocument document = new COSDocument();
        COSStream mockStream1 = new COSStream(document);
        COSStream mockStream2 = new COSStream(document);
        document.addStream(mockStream1);
        document.addStream(mockStream2);
        // Method calls:
        Assertions.assertDoesNotThrow(() -> document.close());
        // Assertions:
        Assertions.assertTrue(document.isClosed());
    }

    @Test
    void closeDocumentWithStreamsListThrowsException() throws Exception {
        // Scenario: Verifies that an IOException thrown by a COSStream in the 'streams' list is rethrown by the document's close method.
        // Covers branches: Branch 1 (not taken), Branch 2 (not taken), Branch 6 (taken), Branch 7 (taken), Branch 8 (not taken), Branch 10 (taken)
        // Setup:
        COSDocument document = new COSDocument();
        COSStream throwingStream = new COSStream(document) {
            @Override
            public void close() throws IOException {
                throw new IOException("Test exception from COSStream in streams list");
            }
        };
        document.addStream(throwingStream);
        // Method calls:
        IOException thrown = Assertions.assertThrows(IOException.class, () -> document.close());
        // Assertions:
        Assertions.assertEquals("Test exception from COSStream in streams list", thrown.getMessage());
        Assertions.assertTrue(document.isClosed());
    }

    @Test
    void closeDocumentWithStreamCache() throws Exception {
        // Scenario: Verifies that a non-null streamCache is closed successfully.
        // Covers branches: Branch 1 (not taken), Branch 2 (not taken), Branch 6 (not taken), Branch 8 (taken), Branch 9 (not taken), Branch 10 (not taken)
        // Setup:
        COSDocument document = new COSDocument();
        RandomAccessStreamCache mockCache = new RandomAccessStreamCache() {
            @Override
            public void close() throws IOException { /* do nothing */ }
            @Override
            public RandomAccessRead createInputStream(RandomAccessRead source, int bufferSize) throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createInputStream() throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createOutputStream() throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createOutputStream(RandomAccessRead source, int bufferSize) throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createRawInputStream() throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createRawOutputStream() throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createView() throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public long getLength() {
                throw new UnsupportedOperationException();
            }
            @Override
            public String toTextString() {
                throw new UnsupportedOperationException();
            }
        };
        document.setStreamCache(mockCache);
        // Method calls:
        Assertions.assertDoesNotThrow(() -> document.close());
        // Assertions:
        Assertions.assertTrue(document.isClosed());
    }

    @Test
    void closeDocumentWithStreamCacheThrowsException() throws Exception {
        // Scenario: Verifies that an IOException thrown by the streamCache is rethrown by the document's close method.
        // Covers branches: Branch 1 (not taken), Branch 2 (not taken), Branch 6 (not taken), Branch 8 (taken), Branch 9 (taken), Branch 10 (taken)
        // Setup:
        COSDocument document = new COSDocument();
        RandomAccessStreamCache throwingCache = new RandomAccessStreamCache() {
            @Override
            public void close() throws IOException {
                throw new IOException("Test exception from Stream Cache");
            }
            @Override
            public RandomAccessRead createInputStream(RandomAccessRead source, int bufferSize) throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createInputStream() throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createOutputStream() throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createOutputStream(RandomAccessRead source, int bufferSize) throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createRawInputStream() throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createRawOutputStream() throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createView() throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public long getLength() {
                throw new UnsupportedOperationException();
            }
            @Override
            public String toTextString() {
                throw new UnsupportedOperationException();
            }
        };
        document.setStreamCache(throwingCache);
        // Method calls:
        IOException thrown = Assertions.assertThrows(IOException.class, () -> document.close());
        // Assertions:
        Assertions.assertEquals("Test exception from Stream Cache", thrown.getMessage());
        Assertions.assertTrue(document.isClosed());
    }

    @Test
    void closeDocumentWithMultipleExceptionsFirstFromObjectPool() throws Exception {
        // Scenario: Verifies that when multiple close operations throw exceptions, only the first encountered exception (from objectPool) is rethrown.
        // Covers branches: Branch 1 (not taken), Branch 2 (taken), Branch 3 (taken), Branch 4 (taken), Branch 5 (taken), Branch 6 (taken), Branch 7 (taken), Branch 8 (taken), Branch 9 (taken), Branch 10 (taken)
        // Setup:
        COSDocument document = new COSDocument();
        COSStream throwingStreamInObjectPool = new COSStream(document) {
            @Override
            public void close() throws IOException {
                throw new IOException("First exception from COSStream in objectPool");
            }
        };
        COSObject streamObject = new COSObject(throwingStreamInObjectPool);
        document.addObject(streamObject);

        COSStream throwingStreamInList = new COSStream(document) {
            @Override
            public void close() throws IOException {
                throw new IOException("Second exception from COSStream in streams list");
            }
        };
        document.addStream(throwingStreamInList);

        RandomAccessStreamCache throwingCache = new RandomAccessStreamCache() {
            @Override
            public void close() throws IOException {
                throw new IOException("Third exception from Stream Cache");
            }
            @Override
            public RandomAccessRead createInputStream(RandomAccessRead source, int bufferSize) throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createInputStream() throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createOutputStream() throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createOutputStream(RandomAccessRead source, int bufferSize) throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createRawInputStream() throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createRawOutputStream() throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public RandomAccessRead createView() throws IOException {
                throw new UnsupportedOperationException();
            }
            @Override
            public long getLength() {
                throw new UnsupportedOperationException();
            }
            @Override
            public String toTextString() {
                throw new UnsupportedOperationException();
            }
        };
        document.setStreamCache(throwingCache);
        // Method calls:
        IOException thrown = Assertions.assertThrows(IOException.class, () -> document.close());
        // Assertions:
        Assertions.assertEquals("First exception from COSStream in objectPool", thrown.getMessage());
        Assertions.assertTrue(document.isClosed());
    }
}