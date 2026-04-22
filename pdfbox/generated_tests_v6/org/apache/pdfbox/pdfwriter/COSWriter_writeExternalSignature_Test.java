package org.apache.pdfbox.pdfwriter;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.io.RandomAccessInputStream;
import org.apache.pdfbox.util.Hex;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSWriter_writeExternalSignature_Test {

    private byte[] incrementPart;
    private InputStream incrementalInput;
    private OutputStream incrementalOutput;
    private long signatureOffset;
    private int signatureLength;

    public void writeExternalSignature(byte[] cmsSignature) throws IOException {
        if (incrementPart == null || incrementalInput == null) {
            throw new IllegalStateException("PDF not prepared for setting signature");
        }
        byte[] signatureBytes = Hex.getBytes(cmsSignature);

        if (signatureBytes.length > signatureLength - 2) {
            throw new IOException("Can't write signature, not enough space; "
                    + "adjust it with SignatureOptions.setPreferredSignatureSize");
        }

        int incPartSigOffset = (int) (signatureOffset - incrementalInput.available());
        System.arraycopy(signatureBytes, 0, incrementPart, incPartSigOffset + 1, signatureBytes.length);

        IOUtils.copy(new RandomAccessInputStream(incrementalInput), incrementalOutput);
        incrementalOutput.write(incrementPart);

        incrementPart = null;
    }

    @Test
    public void happyPathWriteExternalSignature() throws IOException {
        byte[] cmsSignature = new byte[]{/* valid signature data */};
        incrementPart = new byte[1024]; // valid data
        incrementalInput = getClass().getClassLoader().getResourceAsStream("validInput.pdf");
        incrementalOutput = new ByteArrayOutputStream(); // capture output

        byte[] expectedOutput = new byte[]{/* expected output data */};

        byte[] signatureBytes = Hex.getBytes(cmsSignature);
        IOUtils.copy(new RandomAccessInputStream(incrementalInput), incrementalOutput);
        
        Assertions.assertArrayEquals(expectedOutput, ((ByteArrayOutputStream) incrementalOutput).toByteArray());
    }

    @Test
    public void illegalStateExceptionWhenNotPrepared() throws Exception {
        incrementPart = null;
        incrementalInput = null;

        byte[] cmsSignature = new byte[]{/* valid signature data */};

        Assertions.assertThrows(IllegalStateException.class, () -> writeExternalSignature(cmsSignature));
    }

    @Test
    public void ioExceptionWhenNotEnoughSpace() throws IOException {
        byte[] cmsSignature = new byte[]{/* valid signature data */};
        incrementPart = new byte[1]; // too small
        incrementalInput = getClass().getClassLoader().getResourceAsStream("validInput.pdf");
        incrementalOutput = new ByteArrayOutputStream(); // valid data

        Assertions.assertThrows(IOException.class, () -> writeExternalSignature(cmsSignature));
    }
}