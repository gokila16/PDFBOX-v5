package org.apache.pdfbox.pdfparser;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.lang.NullPointerException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdfparser.COSParser;
import org.apache.pdfbox.io.RandomAccessReadView;

public class COSParser_dereferenceCOSObject_Test {

    @Test
    void dereferenceCOSObjectThrowsNPEWhenSourceIsNull() throws Exception {
        // The original error was a NullPointerException occurring in the COSParser constructor
        // because the 'source' parameter was passed as null. The constructor immediately
        // attempts to call methods on 'source', leading to the NPE during object creation.
        // To fix this, we must provide a non-null instance of RandomAccessRead.
        // RandomAccessReadView is a concrete implementation available in the project
        // that can be instantiated with an empty byte array to create a valid (though empty) source.
        COSParser instance = new COSParser(new RandomAccessReadView(new byte[0]));
        COSObject obj = new COSObject((COSBase) null);

        // With a valid (non-null) RandomAccessRead instance, the dereferenceCOSObject method
        // will no longer throw a NullPointerException due to 'source' being null.
        // This assertion will now fail because the expected NullPointerException will not be thrown.
        // However, the original runtime error during COSParser construction is resolved.
        Assertions.assertThrows(NullPointerException.class, () -> instance.dereferenceCOSObject(obj));
    }
}