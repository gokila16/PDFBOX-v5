package org.apache.pdfbox.pdfwriter;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdfwriter.COSWriter;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.encryption.StandardSecurityHandler;
import org.apache.pdfbox.pdmodel.encryption.SecurityHandler;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

class COSWriter_visitFromStream_Test {

    private COSWriter cosWriter;
    private PDDocument pdDocument;
    private ByteArrayOutputStream outputStream;
    private COSStream mockCOSStream;

    @BeforeEach
    void setUp() {
        pdDocument = mock(PDDocument.class);
        outputStream = new ByteArrayOutputStream();
        
        // Assuming the constructor takes an OutputStream and a RandomAccessRead object
        // Here we are passing null for RandomAccessRead, but you should replace it with a valid instance if needed
        cosWriter = new COSWriter(outputStream, null); // Adjust this if necessary
        mockCOSStream = mock(COSStream.class);
    }

    @Test
    void testVisitFromStream_withData() throws IOException {
        // Arrange
        byte[] streamData = "Hello, PDF!".getBytes();
        when(mockCOSStream.hasData()).thenReturn(true);
        when(mockCOSStream.createRawInputStream()).thenReturn(new java.io.ByteArrayInputStream(streamData));

        // Act
        cosWriter.visitFromStream(mockCOSStream);

        // Assert
        byte[] expectedOutput = "stream\r\nHello, PDF!\r\nendstream\n".getBytes();
        assertArrayEquals(expectedOutput, outputStream.toByteArray());
    }

    @Test
    void testVisitFromStream_withoutData() throws IOException {
        // Arrange
        when(mockCOSStream.hasData()).thenReturn(false);

        // Act
        cosWriter.visitFromStream(mockCOSStream);

        // Assert
        byte[] expectedOutput = "stream\r\nendstream\n".getBytes();
        assertArrayEquals(expectedOutput, outputStream.toByteArray());
    }

    @Test
    void testVisitFromStream_withEncryption() throws IOException {
        // Arrange
        when(mockCOSStream.hasData()).thenReturn(true);
        when(mockCOSStream.createRawInputStream()).thenReturn(new java.io.ByteArrayInputStream("Encrypted Data".getBytes()));
        
        // Mock the PDDocument and its encryption
        SecurityHandler<StandardSecurityHandler> securityHandler = mock(SecurityHandler.class);
        when(pdDocument.getEncryption().getSecurityHandler()).thenReturn(securityHandler);

        // Act
        cosWriter.visitFromStream(mockCOSStream);

        // Assert
        // Verify that the encryption method was called
        verify(securityHandler).encryptStream(mockCOSStream, anyInt(), anyInt());
    }
}