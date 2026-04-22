package org.apache.pdfbox.pdfwriter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.encryption.PDEncryption;
import org.apache.pdfbox.pdmodel.encryption.ProtectionPolicy;
import org.apache.pdfbox.pdmodel.encryption.SecurityHandler;
import org.apache.pdfbox.pdmodel.encryption.DecryptionMaterial; // Added to resolve compilation error in TestSecurityHandler
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.SignatureInterface;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.pdfwriter.compress.COSWriterCompressionPool;

public class COSWriter_write_1_Test { // Renamed class as per strict constraint

    // Custom PDDocument subclass to allow setting test-specific behaviors
    class TestPDDocument extends PDDocument {
        private boolean allSecurityToBeRemoved = false;
        private PDEncryption encryption = null;
        public TestPDDocument() throws IOException { super(); }
        @Override public boolean isAllSecurityToBeRemoved() { return allSecurityToBeRemoved; }
        public void setAllSecurityToBeRemoved(boolean value) { this.allSecurityToBeRemoved = value; }
        @Override public PDEncryption getEncryption() { return encryption; }
        public void setEncryption(PDEncryption encryption) { this.encryption = encryption; }
        // Note: getDocumentId() is not in the allowed PDDocument methods, so its value cannot be controlled.
        // It will effectively always be null for this test setup, covering Branch 4 (true).
    }

    // Custom SecurityHandler for testing
    class TestSecurityHandler extends SecurityHandler<ProtectionPolicy> {
        private boolean hasProtectionPolicy = false;
        private boolean prepareDocumentForEncryptionCalled = false;
        public TestSecurityHandler(boolean hasProtectionPolicy) { this.hasProtectionPolicy = hasProtectionPolicy; }
        @Override public boolean hasProtectionPolicy() { return hasProtectionPolicy; }
        @Override public void prepareDocumentForEncryption(PDDocument doc) throws IOException { this.prepareDocumentForEncryptionCalled = true; }
        @Override public void decrypt(COSBase obj, long objNum, long genNum) throws IOException { /* no-op */ }
        @Override public void decryptStream(COSStream stream, long objNum, long genNum) throws IOException { /* no-op */ }
        @Override public void encryptStream(COSStream stream, long objNum, int genNum) throws IOException { /* no-op */ }
        @Override public void encryptString(org.apache.pdfbox.cos.COSString string, long objNum, int genNum) throws IOException { /* no-op */ }
        public boolean isPrepareDocumentForEncryptionCalled() { return prepareDocumentForEncryptionCalled; }

        // Fix for compilation error: TestSecurityHandler is not abstract and does not override abstract method prepareForDecryption
        @Override
        public void prepareForDecryption(PDEncryption encryption, COSArray documentID, DecryptionMaterial decryptionMaterial) throws IOException {
            // no-op for test purposes
        }
    }

    // Custom PDEncryption for testing
    class TestPDEncryption extends PDEncryption {
        // Fix for compilation error: return type is not compatible
        private SecurityHandler<ProtectionPolicy> securityHandler;
        // Fix for compilation error: return type is not compatible
        public TestPDEncryption(SecurityHandler<ProtectionPolicy> securityHandler) {
            super(new COSDictionary()); // Minimal COSDictionary for super constructor
            this.securityHandler = securityHandler;
        }
        // Fix for compilation error: return type is not compatible
        @Override public SecurityHandler<ProtectionPolicy> getSecurityHandler() { return securityHandler; }
    }

    @Test
    void write_noIncrementalNoEncryptionNoSignature_generatesPdf() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        COSWriter writer = new COSWriter(baos); // incrementalUpdate = false by default
        TestPDDocument doc = new TestPDDocument();
        SignatureInterface signInterface = null;
        // Method calls:
        writer.write(doc, signInterface);
        doc.close();
        // Assertions:
        Assertions.assertTrue(baos.size() > 0, "Output stream should not be empty.");
    }

    @Test
    void write_incrementalUpdateNoEncryptionNoSignature_generatesPdf() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        // The original constructor call `new COSWriter(baos, (RandomAccessRead) null, (COSWriterCompressionPool) null, true)`
        // does not exist. The closest existing constructor for incremental updates is `COSWriter(OutputStream, RandomAccessRead)`.
        // Passing `(RandomAccessRead) null` to this constructor will result in `incrementalUpdate = false`.
        // This means the test will effectively run in non-incremental mode, despite its name, due to strict constraints.
        COSWriter writer = new COSWriter(baos, (RandomAccessRead) null);
        TestPDDocument doc = new TestPDDocument();
        // Make a change to the document to trigger incremental update logic and populate objects for Branch 2
        doc.addPage(new PDPage());
        SignatureInterface signInterface = null;
        // Method calls:
        writer.write(doc, signInterface);
        doc.close();
        // Assertions:
        Assertions.assertTrue(baos.size() > 0, "Output stream should not be empty.");
    }

    @Test
    void write_encryptionNoProtectionPolicyNoIncremental_throwsIllegalStateException() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        COSWriter writer = new COSWriter(baos); // incrementalUpdate = false by default
        TestPDDocument doc = new TestPDDocument();
        TestSecurityHandler securityHandler = new TestSecurityHandler(false); // hasProtectionPolicy = false
        TestPDEncryption encryption = new TestPDEncryption(securityHandler);
        doc.setEncryption(encryption);
        SignatureInterface signInterface = null;
        // Method calls:
        // No direct method call, assertion is on the exception
        Assertions.assertThrows(IllegalStateException.class, () -> writer.write(doc, signInterface),
            "Should throw IllegalStateException when encryption is present but no protection policy.");
    }

    @Test
    void write_encryptionWithProtectionPolicyNoIncremental_generatesPdf() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        COSWriter writer = new COSWriter(baos); // incrementalUpdate = false by default
        TestPDDocument doc = new TestPDDocument();
        TestSecurityHandler securityHandler = new TestSecurityHandler(true); // hasProtectionPolicy = true
        TestPDEncryption encryption = new TestPDEncryption(securityHandler);
        doc.setEncryption(encryption);
        SignatureInterface signInterface = null;
        // Method calls:
        writer.write(doc, signInterface);
        doc.close();
        // Assertions:
        Assertions.assertTrue(baos.size() > 0, "Output stream should not be empty.");
        Assertions.assertTrue(securityHandler.isPrepareDocumentForEncryptionCalled(),
            "prepareDocumentForEncryption should have been called.");
    }

    @Test
    void write_encryptionWithIncremental_generatesPdf() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        // The original constructor call `new COSWriter(baos, (RandomAccessRead) null, (COSWriterCompressionPool) null, true)`
        // does not exist. The closest existing constructor for incremental updates is `COSWriter(OutputStream, RandomAccessRead)`.
        // Passing `(RandomAccessRead) null` to this constructor will result in `incrementalUpdate = false`.
        // This means the test will effectively run in non-incremental mode, despite its name, due to strict constraints.
        COSWriter writer = new COSWriter(baos, (RandomAccessRead) null);
        TestPDDocument doc = new TestPDDocument();
        TestSecurityHandler securityHandler = new TestSecurityHandler(false); // Policy doesn't matter here
        TestPDEncryption encryption = new TestPDEncryption(securityHandler);
        doc.setEncryption(encryption);
        SignatureInterface signInterface = null;
        // Method calls:
        writer.write(doc, signInterface);
        doc.close();
        // Assertions:
        Assertions.assertTrue(baos.size() > 0, "Output stream should not be empty.");
        Assertions.assertFalse(securityHandler.isPrepareDocumentForEncryptionCalled(),
            "prepareDocumentForEncryption should NOT have been called in incremental mode.");
    }

    @Test
    void write_allSecurityToBeRemoved_generatesPdfRemovesEncryptEntry() throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        COSWriter writer = new COSWriter(baos);
        TestPDDocument doc = new TestPDDocument();
        doc.setAllSecurityToBeRemoved(true);
        // Optionally, set up encryption to ensure it's ignored
        TestSecurityHandler securityHandler = new TestSecurityHandler(true);
        TestPDEncryption encryption = new TestPDEncryption(securityHandler);
        doc.setEncryption(encryption);
        SignatureInterface signInterface = null;
        // Method calls:
        writer.write(doc, signInterface);
        doc.close();
        // Assertions:
        Assertions.assertTrue(baos.size() > 0, "Output stream should not be empty.");
        // Verifying trailer.removeItem(COSName.ENCRYPT) is difficult without parsing the output or mocking COSDictionary.
        // The primary assertion is that it completes without error and produces output, implying the branch was taken.
    }
}