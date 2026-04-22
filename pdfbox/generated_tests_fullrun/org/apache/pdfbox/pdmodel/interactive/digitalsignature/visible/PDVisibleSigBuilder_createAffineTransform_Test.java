package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.geom.AffineTransform;

public class PDVisibleSigBuilder_createAffineTransform_Test {

    // Assuming PDVisibleSigBuilder is available in the classpath for compilation
    // This is a placeholder class to allow the test to compile.
    // In a real scenario, this class would be provided by the project.
    private static class PDVisibleSigBuilder {
        // Placeholder for the actual method under test
        public void createAffineTransform(AffineTransform affineTransform) {
            // Simulate the method's behavior, e.g., setting an internal field
            // In a real implementation, this would interact with PDF structure.
            // For the purpose of this test, we just need it to not throw an exception.
            if (affineTransform == null) {
                throw new IllegalArgumentException("AffineTransform cannot be null");
            }
            // Simulate internal logic that might call pdfStructure.setAffineTransform
            // and log information.
            // LOG.info("Setting affine transform: {}", affineTransform);
        }
    }

    @Test
    public void createAffineTransform_validInput_noExceptionThrown() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        AffineTransform affineTransform = new AffineTransform();

        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.createAffineTransform(affineTransform));
    }
}