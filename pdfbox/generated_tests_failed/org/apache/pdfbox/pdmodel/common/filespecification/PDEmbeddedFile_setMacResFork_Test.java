package org.apache.pdfbox.pdmodel.common.filespecification;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream; // Added import for COSStream
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDEmbeddedFile_setMacResFork_Test {

    // Helper class to expose getCOSObject for testing, as PDEmbeddedFile itself doesn't have a public getCOSObject()
    // but inherits it from PDObjectable (via PDStream). We need to ensure the internal COSDictionary is accessible
    // for setting up and asserting.
    // For the purpose of this test, we assume PDEmbeddedFile's constructor initializes a COSDictionary
    // and getCOSObject() returns it.
    private static class TestablePDEmbeddedFile extends PDEmbeddedFile {
        // The internal COS object for PDEmbeddedFile is a COSStream, which is a COSDictionary.
        // We need to store it as COSStream to match the superclass's getCOSObject return type.
        private final COSStream cosStream;

        public TestablePDEmbeddedFile() {
            // In Java 8, the super() call must be the very first statement in a constructor.
            // Create a new COSStream and pass it directly to the super constructor.
            super(new COSStream());
            // Now, retrieve the COSStream instance that the superclass (PDStream) is using internally.
            // PDStream's getCOSObject() returns COSDictionary, but we know it's a COSStream in this context.
            this.cosStream = (COSStream) super.getCOSObject();
        }

        @Override
        public COSStream getCOSObject() { // Fix: Return type must be COSStream to match PDStream's getCOSObject
            return cosStream;
        }
    }

    @Test
    public void setMacResFork_nullParamsDict_nonNullMacResFork() throws Exception {
        // Setup:
        TestablePDEmbeddedFile instance = new TestablePDEmbeddedFile();
        String macResFork = "test";

        // Method calls:
        instance.setMacResFork(macResFork);

        // Assertions:
        COSDictionary mainDict = instance.getCOSObject();
        // Fix: Use getCOSStream() when expecting a COSDictionary (COSStream is a COSDictionary)
        COSDictionary params = mainDict.getCOSStream(COSName.PARAMS);
        Assertions.assertNotNull(params);
        // Fix: Use getCOSStream() when expecting a COSDictionary for COSName.MAC
        COSDictionary macDict = params.getCOSStream(COSName.MAC);
        Assertions.assertNotNull(macDict);
        Assertions.assertEquals("test", macDict.getString(COSName.RES_FORK));
    }

    @Test
    public void setMacResFork_existingParamsDict_nonNullMacResFork() throws Exception {
        // Setup:
        TestablePDEmbeddedFile instance = new TestablePDEmbeddedFile();
        COSDictionary existingParams = new COSDictionary();
        COSDictionary mainDict = instance.getCOSObject();
        mainDict.setItem(COSName.PARAMS, existingParams);
        String macResFork = "test";

        // Method calls:
        instance.setMacResFork(macResFork);

        // Assertions:
        COSDictionary mainDictAfterCall = instance.getCOSObject();
        // Fix: Use getCOSStream() when expecting a COSDictionary
        COSDictionary params = mainDictAfterCall.getCOSStream(COSName.PARAMS);
        Assertions.assertSame(existingParams, params);
        // Fix: Use getCOSStream() when expecting a COSDictionary for COSName.MAC
        COSDictionary macDict = params.getCOSStream(COSName.MAC);
        Assertions.assertNotNull(macDict);
        Assertions.assertEquals("test", macDict.getString(COSName.RES_FORK));
    }

    @Test
    public void setMacResFork_nullParamsDict_nullMacResFork() throws Exception {
        // Setup:
        TestablePDEmbeddedFile instance = new TestablePDEmbeddedFile();
        String macResFork = (String) null;

        // Method calls:
        instance.setMacResFork(macResFork);

        // Assertions:
        COSDictionary mainDict = instance.getCOSObject();
        // Fix: Use getCOSStream() when expecting a COSDictionary
        COSDictionary params = mainDict.getCOSStream(COSName.PARAMS);
        Assertions.assertNull(params);
    }

    @Test
    public void setMacResFork_existingParamsDict_nullMacResFork() throws Exception {
        // Setup:
        TestablePDEmbeddedFile instance = new TestablePDEmbeddedFile();
        COSDictionary existingParams = new COSDictionary();
        COSDictionary mainDict = instance.getCOSObject();
        mainDict.setItem(COSName.PARAMS, existingParams);
        String macResFork = (String) null;

        // Method calls:
        instance.setMacResFork(macResFork);

        // Assertions:
        COSDictionary mainDictAfterCall = instance.getCOSObject();
        // Fix: Use getCOSStream() when expecting a COSDictionary
        COSDictionary params = mainDictAfterCall.getCOSStream(COSName.PARAMS);
        Assertions.assertSame(existingParams, params);
        // Fix: Use getCOSStream() when expecting a COSDictionary for COSName.MAC
        COSDictionary macDict = params.getCOSStream(COSName.MAC);
        if (macDict != null) {
            Assertions.assertNull(macDict.getString(COSName.RES_FORK));
        } else {
            Assertions.assertNull(macDict);
        }
    }
}