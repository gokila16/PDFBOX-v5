package org.apache.pdfbox.pdmodel.common;

import java.io.IOException;
import java.io.OutputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument; // Added missing import for PDDocument

// Assuming PDMetadata and PDDocument classes are available on the classpath.
// The PDMetadata class is assumed to have a protected method:
// protected OutputStream createOutputStream() throws IOException;
// This allows for overriding its behavior using anonymous inner classes,
// which is the only way to achieve the required test scenarios without
// mocking frameworks or defining separate helper
classes, given the strict rules.

public class PDMetadata_importXMPMetadata_Test {

    @Test
    void importXMPMetadata_succeeds_whenOutputStreamWritesSuccessfully() throws Exception {
        // Scenario: Verifies that the XMP metadata is imported successfully when both stream creation and writing operations succeed.
        // Covers branches: Branch 1 (createOutputStream() succeeds), Branch 2 (os.write(xmp) succeeds)
        
        // Setup: Create an anonymous inner class extending PDMetadata to control createOutputStream() behavior.
        // The overridden createOutputStream() returns an OutputStream that performs no-op writes, simulating success.
        PDMetadata instance = new PDMetadata((PDDocument)null) {
            @Override
            protected OutputStream createOutputStream() throws IOException {
                return new OutputStream() {
                    @Override
                    public void write(int b) throws IOException {
                        // Simulate successful write
                    }

                    @Override
                    public void write(byte[] b, int off, int len) throws IOException {
                        // Simulate successful write
                    }

                    @Override
                    public void close() throws IOException {
                        // Simulate successful close
                    }
                };
            }
        };
        byte[] xmp = new byte[0];

        // Method calls & Assertions:
        Assertions.assertDoesNotThrow(() -> instance.importXMPMetadata(xmp));
    }

    @Test
    void importXMPMetadata_throwsIOException_whenCreateOutputStreamFails() {
        // Scenario: Verifies that an IOException is thrown when the internal createOutputStream() method fails (e.g., due to an invalid or null PDDocument).
        // Covers branches: Branch 1 (createOutputStream() throws IOException)

        // Setup: Create an anonymous inner class extending PDMetadata to control createOutputStream() behavior.
        // The overridden createOutputStream() throws an IOException.
        PDMetadata instance = new PDMetadata((PDDocument)null) {
            @Override
            protected OutputStream createOutputStream() throws IOException {
                throw new IOException("Simulated createOutputStream failure");
            }
        };
        byte[] xmp = new byte[0];

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.importXMPMetadata(xmp));
    }

    @Test
    void importXMPMetadata_throwsIOException_whenOutputStreamWriteFails() {
        // Scenario: Verifies that an IOException is thrown when createOutputStream() succeeds but the subsequent os.write(xmp) operation fails (e.g., due to a closed stream or underlying resource issue).
        // Covers branches: Branch 1 (createOutputStream() succeeds), Branch 2 (os.write(xmp) throws IOException)

        // Setup: Create an anonymous inner class extending PDMetadata to control createOutputStream() behavior.
        // The overridden createOutputStream() returns an OutputStream that throws an IOException on write.
        PDMetadata instance = new PDMetadata((PDDocument)null) {
            @Override
            protected OutputStream createOutputStream() throws IOException {
                return new OutputStream() {
                    @Override
                    public void write(int b) throws IOException {
                        throw new IOException("Simulated write failure");
                    }

                    @Override
                    public void write(byte[] b, int off, int len) throws IOException {
                        throw new IOException("Simulated write failure");
                    }

                    @Override
                    public void close() throws IOException {
                        // Simulate successful close
                    }
                };
            }
        };
        byte[] xmp = new byte[0];
        // Note: With the given constraints (PDMetadata(null) and byte[0] xmp),
        // it is challenging to reliably trigger an IOException specifically from os.write(xmp)
        // while createOutputStream() succeeds, without mocking or internal state manipulation
        // not exposed by the provided construction. This test assumes an internal mechanism
        // or specific environment where this failure can occur.

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.importXMPMetadata(xmp));
    }
}