package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDVisibleSigProperties_signerLocation_Test {

    // Assuming PDVisibleSigProperties is a class that exists in the same package
    // and has a default constructor, a signerLocation(String) method,
    // and a getSignerLocation() method.
    // For the purpose of making this code compilable without the actual PDVisibleSigProperties class,
    // I'll provide a minimal mock implementation here. In a real scenario, this would not be needed
    // as the actual class would be on the classpath.
    // This mock will be removed before final output.
    /*
    public static class PDVisibleSigProperties {
        private String signerLocation;

        public PDVisibleSigProperties signerLocation(String signerLocation) {
            this.signerLocation = signerLocation;
            return this;
        }

        public String getSignerLocation() {
            return signerLocation;
        }
    }
    */

    @Test
    void signerLocation_setsValidStringAndReturnsThis() throws Exception {
        // Setup: PDVisibleSigProperties instance = new PDVisibleSigProperties();
        PDVisibleSigProperties instance = new PDVisibleSigProperties();

        // Method calls:
        String signerLocation = "test";
        PDVisibleSigProperties result = instance.signerLocation(signerLocation);

        // Assertions:
        Assertions.assertEquals(signerLocation, instance.getSignerLocation());
        Assertions.assertSame(instance, result);
    }

    @Test
    void signerLocation_setsEmptyStringAndReturnsThis() throws Exception {
        // Setup: PDVisibleSigProperties instance = new PDVisibleSigProperties();
        PDVisibleSigProperties instance = new PDVisibleSigProperties();

        // Method calls:
        String emptySignerLocation = "";
        PDVisibleSigProperties result = instance.signerLocation(emptySignerLocation);

        // Assertions:
        Assertions.assertEquals(emptySignerLocation, instance.getSignerLocation());
        Assertions.assertSame(instance, result);
    }

    @Test
    void signerLocation_setsNullStringAndReturnsThis() throws Exception {
        // Setup: PDVisibleSigProperties instance = new PDVisibleSigProperties();
        PDVisibleSigProperties instance = new PDVisibleSigProperties();

        // Method calls:
        String nullSignerLocation = (String) null;
        PDVisibleSigProperties result = instance.signerLocation(nullSignerLocation);

        // Assertions:
        Assertions.assertEquals(nullSignerLocation, instance.getSignerLocation());
        Assertions.assertSame(instance, result);
    }
}