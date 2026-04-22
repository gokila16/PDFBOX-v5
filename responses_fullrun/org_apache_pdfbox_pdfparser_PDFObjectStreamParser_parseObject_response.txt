package org.apache.pdfbox.pdfparser;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.io.RandomAccessRead;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFObjectStreamParser_parseObject_Test {

    // Helper class: TestRandomAccessRead
    // This class is used to control the behavior of the 'source' RandomAccessRead
    // within PDFObjectStreamParser, allowing us to simulate getPosition() and skip()
    // behavior, including throwing IOExceptions.
    private static class TestRandomAccessRead implements RandomAccessRead {
        private long currentPosition = 0;
        private boolean throwOnSkip = false;
        private long lastSkipAmount = 0;

        public TestRandomAccessRead(long initialPosition) {
            this.currentPosition = initialPosition;
        }

        public void setThrowOnSkip(boolean throwOnSkip) {
            this.throwOnSkip = throwOnSkip;
        }

        public long getLastSkipAmount() {
            return lastSkipAmount;
        }

        public void setCurrentPosition(long pos) {
            this.currentPosition = pos;
        }

        @Override
        public void close() throws IOException { /* no-op */ }

        @Override
        public void seek(long position) throws IOException {
            this.currentPosition = position;
        }

        @Override
        public long getPosition() throws IOException {
            return currentPosition;
        }

        @Override
        public int read() throws IOException {
            if (throwOnSkip) throw new IOException("Simulated IOException during read");
            currentPosition++;
            return -1; // EOF for simplicity
        }

        @Override
        public int read(byte[] b, int offset, int length) throws IOException {
            if (throwOnSkip) throw new IOException("Simulated IOException during read");
            currentPosition += length;
            return -1; // EOF for simplicity
        }

        @Override
        public long length() throws IOException {
            return 0; // Not relevant for these tests
        }

        @Override
        public boolean isClosed() {
            return false;
        }

        @Override
        public int available() throws IOException {
            return 0;
        }

        @Override
        public long skip(long n) throws IOException {
            if (throwOnSkip) {
                throw new IOException("Simulated IOException during skip");
            }
            this.lastSkipAmount = n;
            currentPosition += n;
            return n;
        }

        @Override
        public boolean isEof() throws IOException {
            return true; // Always EOF for simplicity, not relevant for these tests
        }
    }

    // Helper class: TestCOSStream
    // This class extends COSStream to allow injecting our TestRandomAccessRead
    // and setting the COSName.FIRST value in its dictionary, which PDFObjectStreamParser reads.
    private static class TestCOSStream extends COSStream {
        private TestRandomAccessRead testRandomAccessRead;

        public TestCOSStream(COSDictionary dictionary, InputStream inputStream, TestRandomAccessRead testRandomAccessRead, int firstObjectValue) throws IOException {
            super(dictionary, inputStream);
            this.testRandomAccessRead = testRandomAccessRead;
            // Set COSName.FIRST in the dictionary, which PDFObjectStreamParser reads for 'firstObject'.
            dictionary.setInt(COSName.FIRST, firstObjectValue);
        }

        @Override
        public RandomAccessRead createInputStream() throws IOException {
            return testRandomAccessRead;
        }
    }

    // Helper class: DummyCOSStream
    // A concrete COSStream subclass that can be returned by parseDirObject()
    // and allows verification of the setDirect(false) call.
    private static class DummyCOSStream extends COSStream {
        private boolean direct = true; // Default is true

        public DummyCOSStream() throws IOException {
            super(new COSDictionary(), new ByteArrayInputStream(new byte[0]));
        }

        @Override
        public void setDirect(boolean direct) {
            this.direct = direct;
        }

        public boolean isDirect() {
            return direct;
        }
    }

    // Helper class: TestPDFObjectStreamParser
    // This class extends PDFObjectStreamParser to override protected methods
    // privateReadObjectNumbers() and parseDirObject(), allowing us to control
    // their return values and behavior for testing.
    private static class TestPDFObjectStreamParser extends PDFObjectStreamParser {
        private Map<Long, Integer> mockObjectNumbers;
        private COSBase mockParsedObject;
        private boolean throwOnParseDirObject = false;

        public TestPDFObjectStreamParser(TestCOSStream stream, COSDocument document) throws IOException {
            super(stream, document);
        }

        public void setMockObjectNumbers(Map<Long, Integer> mockObjectNumbers) {
            this.mockObjectNumbers = mockObjectNumbers;
        }

        public void setMockParsedObject(COSBase mockParsedObject) {
            this.mockParsedObject = mockParsedObject;
        }

        public void setThrowOnParseDirObject(boolean throwOnParseDirObject) {
            this.throwOnParseDirObject = throwOnParseDirObject;
        }

        @Override
        protected Map<Long, Integer> privateReadObjectNumbers() throws IOException {
            return mockObjectNumbers != null ? mockObjectNumbers : new HashMap<>();
        }

        @Override
        protected COSBase parseDirObject() throws IOException {
            if (throwOnParseDirObject) {
                throw new IOException("Simulated IOException from parseDirObject");
            }
            return mockParsedObject;
        }
    }

    @Test
    void parseObjectReturnsObjectWhenFoundNoSkip() throws IOException {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        InputStream inputStream = new ByteArrayInputStream(new byte[0]);
        TestRandomAccessRead testSource = new TestRandomAccessRead(0); // parser.source.getPosition() returns 0
        TestCOSStream cosStream = new TestCOSStream(dictionary, inputStream, testSource, 0); // parser.firstObject is 0
        COSDocument document = new COSDocument((RandomAccessRead) null);

        TestPDFObjectStreamParser parser = new TestPDFObjectStreamParser(cosStream, document);

        Map<Long, Integer> objectNumbers = new HashMap<>();
        objectNumbers.put(1L, 100); // privateReadObjectNumbers().get(1L) returns 100
        parser.setMockObjectNumbers(objectNumbers);

        DummyCOSStream mockStreamObject = new DummyCOSStream();
        parser.setMockParsedObject(mockStreamObject); // parseDirObject() returns a COSBase (specifically, a COSStream)

        // Method calls
        COSBase result = parser.parseObject(1L);

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSBase); // Verifies a COSBase object is returned.
        Assertions.assertFalse(mockStreamObject.isDirect()); // Verifies Branch 5: streamObject.setDirect(false) is called
        Assertions.assertEquals(0, testSource.getLastSkipAmount()); // Verifies Branch 4 (false): no skip for firstObject
    }

    @Test
    void parseObjectReturnsNullWhenNotFound() throws IOException {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        InputStream inputStream = new ByteArrayInputStream(new byte[0]);
        TestRandomAccessRead testSource = new TestRandomAccessRead(0);
        TestCOSStream cosStream = new TestCOSStream(dictionary, inputStream, testSource, 0);
        COSDocument document = new COSDocument((RandomAccessRead) null);

        TestPDFObjectStreamParser parser = new TestPDFObjectStreamParser(cosStream, document);

        Map<Long, Integer> objectNumbers = new HashMap<>();
        // objectNumbers does not contain 2L, so privateReadObjectNumbers().get(2L) returns null.
        parser.setMockObjectNumbers(objectNumbers);

        // Method calls
        COSBase result = parser.parseObject(2L);

        // Assertions
        Assertions.assertNull(result);
    }

    @Test
    void parseObjectReturnsObjectWhenFoundWithSkip() throws IOException {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        InputStream inputStream = new ByteArrayInputStream(new byte[0]);
        TestRandomAccessRead testSource = new TestRandomAccessRead(0); // parser.source.getPosition() returns 0
        TestCOSStream cosStream = new TestCOSStream(dictionary, inputStream, testSource, 50); // parser.firstObject is 50
        COSDocument document = new COSDocument((RandomAccessRead) null);

        TestPDFObjectStreamParser parser = new TestPDFObjectStreamParser(cosStream, document);

        Map<Long, Integer> objectNumbers = new HashMap<>();
        objectNumbers.put(3L, 200); // privateReadObjectNumbers().get(3L) returns 200
        parser.setMockObjectNumbers(objectNumbers);

        DummyCOSStream mockStreamObject = new DummyCOSStream();
        parser.setMockParsedObject(mockStreamObject); // parseDirObject() returns a COSBase

        // Method calls
        COSBase result = parser.parseObject(3L);

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSBase); // Verifies a COSBase object is returned.
        Assertions.assertEquals(50, testSource.getLastSkipAmount()); // Verifies Branch 4 (true): parser.source.skip(50) is called.
        Assertions.assertFalse(mockStreamObject.isDirect()); // Verifies Branch 5: streamObject.setDirect(false) is called
    }

    @Test
    void parseObjectReturnsNullWhenParseDirObjectReturnsNull() throws IOException {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        InputStream inputStream = new ByteArrayInputStream(new byte[0]);
        TestRandomAccessRead testSource = new TestRandomAccessRead(0);
        TestCOSStream cosStream = new TestCOSStream(dictionary, inputStream, testSource, 0);
        COSDocument document = new COSDocument((RandomAccessRead) null);

        TestPDFObjectStreamParser parser = new TestPDFObjectStreamParser(cosStream, document);

        Map<Long, Integer> objectNumbers = new HashMap<>();
        objectNumbers.put(4L, 300); // privateReadObjectNumbers().get(4L) returns 300
        parser.setMockObjectNumbers(objectNumbers);

        parser.setMockParsedObject(null); // parser.parseDirObject() returns null.

        // Method calls
        COSBase result = parser.parseObject(4L);

        // Assertions
        Assertions.assertNull(result);
    }

    @Test
    void parseObjectThrowsIOExceptionOnParsingError() throws IOException {
        // Setup
        COSDictionary dictionary = new COSDictionary();
        InputStream inputStream = new ByteArrayInputStream(new byte[0]);
        TestRandomAccessRead testSource = new TestRandomAccessRead(0);
        TestCOSStream cosStream = new TestCOSStream(dictionary, inputStream, testSource, 50); // firstObject is 50, so skip will be attempted
        COSDocument document = new COSDocument((RandomAccessRead) null);

        TestPDFObjectStreamParser parser = new TestPDFObjectStreamParser(cosStream, document);

        Map<Long, Integer> objectNumbers = new HashMap<>();
        objectNumbers.put(5L, 400); // privateReadObjectNumbers().get(5L) returns 400
        parser.setMockObjectNumbers(objectNumbers);

        // Configure testSource to throw IOException when skip() is called.
        testSource.setThrowOnSkip(true);

        // Method calls & Assertions
        Assertions.assertThrows(IOException.class, () -> parser.parseObject(5L));
    }
}