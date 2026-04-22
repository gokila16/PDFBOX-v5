package org.apache.pdfbox.pdmodel.font;

import java.util.HashMap;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.util.Vector;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCIDFont_getPositionVector_Test {

    private final Map<Integer, Vector> positionVectors = new HashMap<>();
    private final Vector defaultVector = new Vector(0, 0); // Define your default vector here
    private final Log log = LogFactory.getLog(PDCIDFont_getPositionVector_Test.class);

    // Assuming receiver is an instance of the class containing the getPositionVector method
    private final PDCIDFont receiver = new PDCIDFontImpl(positionVectors); // Replace with a concrete implementation

    @Test
    public void happyPathTest() throws Exception {
        int code = 0;
        Vector expectedVector = new Vector(1, 1); // Define your expected vector for code 0 here
        Vector result = receiver.getPositionVector(code);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(expectedVector, result);
    }

    @Test
    public void defaultPositionVectorTest() throws Exception {
        int code = 9999; // Assuming 9999 is a code that does not exist in positionVectors.
        Vector result = receiver.getPositionVector(code);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(defaultVector, result);
    }

    @Test
    public void nullCodeTest() throws Exception {
        int code = 0; // This will be ignored as we are testing null input.
        Assertions.assertThrows(NullPointerException.class, () -> receiver.getPositionVector((Integer) null));
    }
}