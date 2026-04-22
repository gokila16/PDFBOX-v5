package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSObject_getObject_Test {

    private static final Log LOG = LogFactory.getLog(COSObject_getObject_Test.class);

    private class MockParser {
        private int callCount = 0;

        public COSBase dereferenceCOSObject(COSObject cosObject) throws IOException {
            callCount++;
            return new COSObject(); // Assuming COSObject is a concrete implementation of COSBase
        }

        public int getCallCount() {
            return callCount;
        }
    }

    @Test
    public void happyPathGetObject() throws IOException {
        MockParser parser = new MockParser();
        COSObject cosObject = new COSObject(parser);
        COSBase baseObject = cosObject.getObject();
        Assertions.assertNotNull(baseObject);
    }

    @Test
    public void dereferenceCalledOnce() throws IOException {
        MockParser parser = new MockParser();
        COSObject cosObject = new COSObject(parser);
        cosObject.getObject();
        Assertions.assertEquals(1, parser.getCallCount());
    }

    @Test
    public void nullParserThrowsException() throws Exception {
        COSObject cosObject = new COSObject((MockParser) null);
        Assertions.assertThrows(NullPointerException.class, () -> cosObject.getObject());
    }
}