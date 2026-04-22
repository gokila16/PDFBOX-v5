package org.apache.pdfbox.pdmodel;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSBase; // Implicitly available as it's in the same package as COSObject
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DefaultResourceCache_removeExtState_Test {

    @Test
    void removeExtStateWhenExtGStateExists() throws Exception {
        // Setup:
        DefaultResourceCache instance = new DefaultResourceCache();
        // Fix: Adhere to constraint 7: "NEVER pass bare null to any overloaded method. Always cast: (File) null, (InputStream) null, (String) null."
        // COSBase is the type expected by COSObject's constructor and is implicitly available as it's in the same package as COSObject.
        COSObject indirect = new COSObject((COSBase) null);
        PDExtendedGraphicsState expectedExtGState = new PDExtendedGraphicsState(); // Assuming PDExtendedGraphicsState can be instantiated for test setup
        // The original test directly accessed and assigned to the private 'extGStates' field,
        // which violates the constraint "Do NOT access private fields or methods of any class".
        // Instead, use the public API method 'putExtGState' provided by the DefaultResourceCache class
        // (which implements PDResourcesCache).
        instance.putExtGState(indirect, expectedExtGState);

        // Method calls:
        PDExtendedGraphicsState result = instance.removeExtState(indirect);

        // Assertions:
        assertEquals(expectedExtGState, result);
        // Verify removal using the public API 'getExtGState' instead of direct field access.
        assertNull(instance.getExtGState(indirect));
    }

    @Test
    void removeExtStateWhenExtGStateDoesNotExist() throws Exception {
        // Setup:
        DefaultResourceCache instance = new DefaultResourceCache();
        // Fix: Adhere to constraint 7: "NEVER pass bare null to any overloaded method. Always cast: (File) null, (InputStream) null, (String) null."
        // COSBase is the type expected by COSObject's constructor and is implicitly available as it's in the same package as COSObject.
        COSObject indirect = new COSObject((COSBase) null);
        // The DefaultResourceCache constructor initializes its internal maps (like extGStates) as empty.
        // Therefore, no explicit setup is needed here to ensure extGStates is empty.

        // Method calls:
        PDExtendedGraphicsState result = instance.removeExtState(indirect);

        // Assertions:
        assertNull(result);
        // Verify that the item is still not present using the public API 'getExtGState'.
        assertNull(instance.getExtGState(indirect));
    }
}