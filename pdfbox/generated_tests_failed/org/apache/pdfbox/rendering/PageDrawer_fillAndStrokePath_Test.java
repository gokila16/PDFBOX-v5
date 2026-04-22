package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.awt.geom.GeneralPath;

public class PageDrawer_fillAndStrokePath_Test {

    @Test
    void fillAndStrokePath_validWindingRule_completesSuccessfully() throws IOException {
        // Setup:
        // Assuming PageDrawer is available on the classpath and its constructor does not throw IOException
        // or that any IOException from the constructor is covered by the method's throws clause.
        PageDrawer instance = new PageDrawer(null);
        int windingRule = 0;

        // Method calls & Assertions:
        // The lambda expression can throw IOException, which is a checked exception.
        // Even though Assertions.assertDoesNotThrow is designed to catch Throwables,
        // the Java compiler requires the enclosing method to explicitly declare the checked exception
        // that the lambda might throw. Changing the method signature to throws IOException
        // explicitly satisfies this requirement.
        Assertions.assertDoesNotThrow(() -> instance.fillAndStrokePath(windingRule));
    }

    @Test
    void fillAndStrokePath_invalidWindingRule_throwsIOException() {
        // Setup:
        // Assuming PageDrawer is available on the classpath and its constructor does not throw IOException.
        PageDrawer instance = new PageDrawer(null);
        int windingRule = -1; // An invalid winding rule value, assumed to trigger an IOException in fillPath.

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.fillAndStrokePath(windingRule));
    }
}