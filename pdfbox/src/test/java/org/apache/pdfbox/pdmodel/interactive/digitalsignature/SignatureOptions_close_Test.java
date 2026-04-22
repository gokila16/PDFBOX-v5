package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.io.IOException;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible.PDVisibleSigProperties;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// Assuming PDVisibleSigProperties and RandomAccessRead are concrete classes
// with a public void close() throws IOException method.
// Assuming SignatureOptions has public fields:
// public PDVisibleSigProperties visualSignature;
// public RandomAccessRead pdfSource;
// These classes are expected to be available in the test environment.

public class SignatureOptions_close_Test {

    @Test
    public void closeWhenBothDependenciesAreNull() throws Exception {
        SignatureOptions instance = new SignatureOptions();
        // visualSignature and pdfSource are assumed to be null by default
        // or explicitly set to null.
        instance.visualSignature = null;
        instance.pdfSource = null;

        // No exception is thrown
        Assertions.assertDoesNotThrow(() -> instance.close());
    }

    @Test
    public void closeWhenVisualSignatureIsNotNullAndPdfSourceIsNull() throws IOException {
        SignatureOptions instance = new SignatureOptions();
        
        final boolean[] visualSignatureCloseCalled = {false};
        instance.visualSignature = new PDVisibleSigProperties() {
            @Override
            public void close() throws IOException {
                visualSignatureCloseCalled[0] = true;
                // Simulate normal execution
            }
        };
        instance.pdfSource = null; // Ensure pdfSource is null

        instance.close();

        // No exception is thrown
        Assertions.assertTrue(visualSignatureCloseCalled[0], "visualSignature.close() should have been called.");
    }

    @Test
    public void closeWhenVisualSignatureIsNullAndPdfSourceIsNotNull() throws IOException {
        SignatureOptions instance = new SignatureOptions();
        
        instance.visualSignature = null; // Ensure visualSignature is null
        final boolean[] pdfSourceCloseCalled = {false};
        instance.pdfSource = new RandomAccessRead() {
            @Override
            public void close() throws IOException {
                pdfSourceCloseCalled[0] = true;
                // Simulate normal execution
            }
        };

        instance.close();

        // No exception is thrown
        Assertions.assertTrue(pdfSourceCloseCalled[0], "pdfSource.close() should have been called.");
    }

    @Test
    public void closeWhenBothDependenciesAreNotNull() throws IOException {
        SignatureOptions instance = new SignatureOptions();
        
        final boolean[] visualSignatureCloseCalled = {false};
        instance.visualSignature = new PDVisibleSigProperties() {
            @Override
            public void close() throws IOException {
                visualSignatureCloseCalled[0] = true;
                // Simulate normal
execution
            }
        };

        final boolean[] pdfSourceCloseCalled = {false};
        instance.pdfSource = new RandomAccessRead() {
            @Override
            public void close() throws IOException {
                pdfSourceCloseCalled[0] = true;
                // Simulate normal execution
            }
        };

        instance.close();

        // No exception is thrown
        Assertions.assertTrue(visualSignatureCloseCalled[0], "visualSignature.close() should have been called.");
        Assertions.assertTrue(pdfSourceCloseCalled[0], "pdfSource.close() should have been called.");
    }

    @Test
    public void closeThrowsIOExceptionWhenVisualSignatureCloseFails() throws Exception {
        SignatureOptions instance = new SignatureOptions();
        
        instance.visualSignature = new PDVisibleSigProperties() {
            @Override
            public void close() throws IOException {
                throw new IOException("Mock visualSignature.close() failed");
            }
        };
        instance.pdfSource = null; // Ensure pdfSource is null

        Assertions.assertThrows(IOException.class, () -> instance.close());
    }

    @Test
    public void closeThrowsIOExceptionWhenPdfSourceCloseFails() throws Exception {
        SignatureOptions instance = new SignatureOptions();
        
        instance.visualSignature = null; // Ensure visualSignature is null
        instance.pdfSource = new RandomAccessRead() {
            @Override
            public void close() throws IOException {
                throw new IOException("Mock pdfSource.close() failed");
            }
        };

        Assertions.assertThrows(IOException.class, () -> instance.close());
    }

    @Test
    public void closeThrowsIOExceptionWhenBothDependenciesCloseFail() throws Exception {
        SignatureOptions instance = new SignatureOptions();
        
        instance.visualSignature = new PDVisibleSigProperties() {
            @Override
            public void close() throws IOException {
                throw new IOException("Mock visualSignature.close() failed");
            }
        };

        instance.pdfSource = new RandomAccessRead() {
            @Override
            public void close() throws IOException {
                throw new IOException("Mock pdfSource.close() failed");
            }
        };

        // The plan states: "The exception from pdfSource.close() should be propagated."
        // This implies the SignatureOptions.close() method prioritizes the pdfSource exception.
        IOException thrown = Assertions.assertThrows(IOException.class, () -> instance.close());
        Assertions.assertEquals("Mock pdfSource.close() failed", thrown.getMessage(),
                "The exception from pdfSource.close() should be propagated as the primary exception.");
    }
}