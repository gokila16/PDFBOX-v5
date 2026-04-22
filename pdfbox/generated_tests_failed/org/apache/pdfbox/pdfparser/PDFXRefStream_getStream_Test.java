package org.apache.pdfbox.pdfparser;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSVisitor;
import org.apache.pdfbox.pdfparser.xref.PDFXRefStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PDFXRefStream_getStream_Test {

    private static class TestCOSBase extends COSBase {
        boolean directSet = false;
        @Override
        public void setDirect(boolean direct) {
            this.directSet = direct;
        }
        @Override
        public boolean isDirect() {
            return directSet;
        }
        @Override
        public void accept(COSVisitor visitor) throws IOException {
            // Not relevant for this test
        }
        @Override
        public void writePDF(OutputStream output) throws IOException {
            // Not relevant for this test
        }
    }

    private static class TestOutputStream extends OutputStream {
        boolean flushed = false;
        ByteArrayOutputStream delegate = new ByteArrayOutputStream();
        @Override
        public void write(int b) throws IOException {
            delegate.write(b);
        }
        @Override
        public void flush() throws IOException {
            flushed = true;
            super.flush();
        }
    }

    private static class TestCOSStream extends COSStream {
        COSName capturedType;
        COSName capturedXRef;
        COSName capturedSizeName;
        long capturedSizeValue;
        COSName capturedIndexName;
        COSArray capturedIndexArray;
        COSName capturedWName;
        COSArray capturedWArray;
        COSBase capturedFilter;
        TestOutputStream mockOutputStream;
        boolean createOutputStreamCalled = false;
        Set<COSName> mockKeySet = new HashSet<>();
        Map<COSName, COSBase> mockDictionaryObjects = new HashMap<>();

        public TestCOSStream(COSDocument document) {
            super(document);
        }

        @Override
        public void setItem(COSName key, COSBase value) {
            if (COSName.TYPE.equals(key)) {
                capturedType = key;
                capturedXRef = (COSName) value;
            } else if (COSName.INDEX.equals(key)) {
                capturedIndexName = key;
                capturedIndexArray = (COSArray) value;
            } else if (COSName.W.equals(key)) {
                capturedWName = key;
                capturedWArray = (COSArray) value;
            }
            // Do not call super.setItem to adhere to allowed signatures if COSDictionary methods are not listed
            mockDictionaryObjects.put(key, value); // Store for getDictionaryObject
        }

        @Override
        public void setLong(COSName key, long value) {
            if (COSName.SIZE.equals(key)) {
                capturedSizeName = key;
                capturedSizeValue = value;
            }
            // Do not call super.setLong to adhere to allowed signatures if COSDictionary methods are not listed
            mockDictionaryObjects.put(key, COSInteger.get(value)); // Store as COSInteger for getDictionaryObject
        }

        @Override
        public OutputStream createOutputStream(COSBase filters) throws IOException {
            createOutputStreamCalled = true;
            capturedFilter = filters;
            if (mockOutputStream != null) {
                return mockOutputStream;
            }
            return new TestOutputStream();
        }

        @Override
        public Set<COSName> keySet() {
            return mockKeySet;
        }

        @Override
        public COSBase getDictionaryObject(COSName key) {
            return mockDictionaryObjects.getOrDefault(key, new TestCOSBase());
        }
    }

    private static class TestPDFXRefStream extends PDFXRefStream {
        List<Long> mockIndexEntry = Collections.emptyList();
        int[] mockWEntry = new int[0];
        boolean writeStreamDataCalled = false;
        OutputStream capturedOutputStreamForWriteStreamData;
        int[] capturedWEntryForWriteStreamData;

        public TestPDFXRefStream(COSDocument document) {
            super(document);
            this.stream = new TestCOSStream(document);
        }

        @Override
        protected List<Long> getIndexEntry() {
            return mockIndexEntry;
        }

        @Override
        protected int[] getWEntry() {
            return mockWEntry;
        }

        @Override
        protected void writeStreamData(OutputStream outputStream, int[] wEntry) throws IOException {
            writeStreamDataCalled = true;
            capturedOutputStreamForWriteStreamData = outputStream;
            capturedWEntryForWriteStreamData = wEntry;
            outputStream.write(new byte[]{1, 2, 3});
        }

        public TestCOSStream getTestCOSStream() {
            return (TestCOSStream) this.stream;
        }
    }

    private static class ThrowingCOSStream extends TestCOSStream {
        public ThrowingCOSStream(COSDocument document) {
            super(document);
        }

        @Override
        public OutputStream createOutputStream(COSBase filters) throws IOException {
            throw new IOException("Test IOException during stream creation");
        }
    }

    private static class TestPDFXRefStreamWithThrowingStream extends TestPDFXRefStream {
        public TestPDFXRefStreamWithThrowingStream(COSDocument document) {
            super(document);
            this.stream = new ThrowingCOSStream(document);
        }
    }

    @Test
    @DisplayName("getStreamThrowsIllegalArgumentExceptionWhenSizeIsNegativeOne")
    void getStreamThrowsIllegalArgumentExceptionWhenSizeIsNegativeOne() throws Exception {
        PDFXRefStream instance = new TestPDFXRefStream((COSDocument) null);
        instance.size = -1;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.getStream());
    }

    @Test
    @DisplayName("getStreamSuccessfullyCreatesStreamWithEmptyEntries")
    void getStreamSuccessfullyCreatesStreamWithEmptyEntries() throws IOException {
        TestPDFXRefStream instance = new TestPDFXRefStream((COSDocument) null);
        instance.size = 10;
        TestCOSStream testCOSStream = instance.getTestCOSStream();
        TestOutputStream testOutputStream = new TestOutputStream();
        testCOSStream.mockOutputStream = testOutputStream;

        COSStream resultStream = instance.getStream();

        Assertions.assertEquals(COSName.TYPE, testCOSStream.capturedType);
        Assertions.assertEquals(COSName.XREF, testCOSStream.capturedXRef);
        Assertions.assertEquals(COSName.SIZE, testCOSStream.capturedSizeName);
        Assertions.assertEquals(10L, testCOSStream.capturedSizeValue);
        Assertions.assertEquals(COSName.INDEX, testCOSStream.capturedIndexName);
        Assertions.assertNotNull(testCOSStream.capturedIndexArray);
        // Assert that accessing index 0 throws IndexOutOfBoundsException for an empty array
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> testCOSStream.capturedIndexArray.getObject(0));
        Assertions.assertEquals(COSName.W, testCOSStream.capturedWName);
        Assertions.assertNotNull(testCOSStream.capturedWArray);
        // Assert that accessing index 0 throws IndexOutOfBoundsException for an empty array
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> testCOSStream.capturedWArray.getObject(0));
        Assertions.assertTrue(testCOSStream.createOutputStreamCalled);
        Assertions.assertEquals(COSName.FLATE_DECODE, testCOSStream.capturedFilter);
        Assertions.assertTrue(instance.writeStreamDataCalled);
        Assertions.assertSame(testOutputStream, instance.capturedOutputStreamForWriteStreamData);
        Assertions.assertArrayEquals(new int[0], instance.capturedWEntryForWriteStreamData);
        Assertions.assertTrue(testOutputStream.flushed);
        Assertions.assertSame(testCOSStream, resultStream);
    }

    @Test
    @DisplayName("getStreamSuccessfullyCreatesStreamWithPopulatedEntries")
    void getStreamSuccessfullyCreatesStreamWithPopulatedEntries() throws IOException {
        TestPDFXRefStream instance = new TestPDFXRefStream((COSDocument) null);
        instance.size = 10;
        instance.mockIndexEntry = List.of(1L, 2L);
        instance.mockWEntry = new int[]{1, 2, 3};
        TestCOSStream testCOSStream = instance.getTestCOSStream();
        TestOutputStream testOutputStream = new TestOutputStream();
        testCOSStream.mockOutputStream = testOutputStream;

        COSStream resultStream = instance.getStream();

        Assertions.assertEquals(COSName.INDEX, testCOSStream.capturedIndexName);
        Assertions.assertNotNull(testCOSStream.capturedIndexArray);
        Assertions.assertEquals(COSInteger.get(1), testCOSStream.capturedIndexArray.getObject(0));
        Assertions.assertEquals(COSInteger.get(2), testCOSStream.capturedIndexArray.getObject(1));
        // Check that it doesn't have more than 2 elements by asserting IndexOutOfBoundsException
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> testCOSStream.capturedIndexArray.getObject(2));
        Assertions.assertEquals(COSName.W, testCOSStream.capturedWName);
        Assertions.assertNotNull(testCOSStream.capturedWArray);
        Assertions.assertEquals(COSInteger.get(1), testCOSStream.capturedWArray.getObject(0));
        Assertions.assertEquals(COSInteger.get(2), testCOSStream.capturedWArray.getObject(1));
        Assertions.assertEquals(COSInteger.get(3), testCOSStream.capturedWArray.getObject(2));
        // Check that it doesn't have more than 3 elements by asserting IndexOutOfBoundsException
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> testCOSStream.capturedWArray.getObject(3));
        Assertions.assertArrayEquals(new int[]{1, 2, 3}, instance.capturedWEntryForWriteStreamData);
        Assertions.assertSame(testCOSStream, resultStream);
    }

    @Test
    @DisplayName("getStreamHandlesIOExceptionDuringOutputStreamCreation")
    void getStreamHandlesIOExceptionDuringOutputStreamCreation() throws Exception {
        TestPDFXRefStreamWithThrowingStream instance = new TestPDFXRefStreamWithThrowingStream((COSDocument) null);
        instance.size = 10;
        TestCOSStream testCOSStream = instance.getTestCOSStream(); // This will be ThrowingCOSStream

        IOException thrown = Assertions.assertThrows(IOException.class, () -> instance.getStream());
        Assertions.assertEquals("Test IOException during stream creation", thrown.getMessage());
        Assertions.assertEquals(COSName.TYPE, testCOSStream.capturedType);
        Assertions.assertEquals(COSName.XREF, testCOSStream.capturedXRef);
        Assertions.assertEquals(COSName.SIZE, testCOSStream.capturedSizeName);
        Assertions.assertEquals(10L, testCOSStream.capturedSizeValue);
    }

    @Test
    @DisplayName("getStreamSetsDirectFlagForNonSpecialKeys")
    void getStreamSetsDirectFlagForNonSpecialKeys() throws IOException {
        TestPDFXRefStream instance = new TestPDFXRefStream((COSDocument) null);
        instance.size = 10;
        TestCOSStream testCOSStream = instance.getTestCOSStream();
        TestOutputStream testOutputStream = new TestOutputStream();
        testCOSStream.mockOutputStream = testOutputStream;
        Set<COSName> keySet = new HashSet<>();
        // Replaced COSName.getPDFName with an existing COSName constant
        COSName nonSpecialKey = COSName.TYPE; 
        keySet.add(nonSpecialKey);
        testCOSStream.mockKeySet = keySet;
        TestCOSBase mockCOSBase = new TestCOSBase();
        testCOSStream.mockDictionaryObjects.put(nonSpecialKey, mockCOSBase);

        instance.getStream();

        Assertions.assertTrue(mockCOSBase.isDirect());
    }

    @Test
    @DisplayName("getStreamSkipsSettingDirectFlagForRootInfoPrevKeys")
    void getStreamSkipsSettingDirectFlagForRootInfoPrevKeys() throws IOException {
        TestPDFXRefStream instance = new TestPDFXRefStream((COSDocument) null);
        instance.size = 10;
        TestCOSStream testCOSStream = instance.getTestCOSStream();
        TestOutputStream testOutputStream = new TestOutputStream();
        testCOSStream.mockOutputStream = testOutputStream;
        Set<COSName> keySet = new HashSet<>();
        keySet.add(COSName.ROOT);
        keySet.add(COSName.INFO);
        keySet.add(COSName.PREV);
        testCOSStream.mockKeySet = keySet;
        TestCOSBase mockRootBase = new TestCOSBase();
        TestCOSBase mockInfoBase = new TestCOSBase();
        TestCOSBase mockPrevBase = new TestCOSBase();
        testCOSStream.mockDictionaryObjects.put(COSName.ROOT, mockRootBase);
        testCOSStream.mockDictionaryObjects.put(COSName.INFO, mockInfoBase);
        testCOSStream.mockDictionaryObjects.put(COSName.PREV, mockPrevBase);

        instance.getStream();

        Assertions.assertFalse(mockRootBase.isDirect());
        Assertions.assertFalse(mockInfoBase.isDirect());
        Assertions.assertFalse(mockPrevBase.isDirect());
    }

    @Test
    @DisplayName("getStreamSkipsSettingDirectFlagForEncryptKey")
    void getStreamSkipsSettingDirectFlagForEncryptKey() throws IOException {
        TestPDFXRefStream instance = new TestPDFXRefStream((COSDocument) null);
        instance.size = 10;
        TestCOSStream testCOSStream = instance.getTestCOSStream();
        TestOutputStream testOutputStream = new TestOutputStream();
        testCOSStream.mockOutputStream = testOutputStream;
        Set<COSName> keySet = new HashSet<>();
        keySet.add(COSName.ENCRYPT);
        testCOSStream.mockKeySet = keySet;
        TestCOSBase mockEncryptBase = new TestCOSBase();
        testCOSStream.mockDictionaryObjects.put(COSName.ENCRYPT, mockEncryptBase);

        instance.getStream();

        Assertions.assertFalse(mockEncryptBase.isDirect());
    }
}