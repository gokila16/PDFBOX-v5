package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.io.InputStream; // Added this import as PDPage.getContents() returns InputStream
import java.io.ByteArrayOutputStream; // Added this import from SOURCE FILE IMPORTS
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.util.Matrix;
// Removed import org.apache.pdfbox.cos.COSStream; as it's no longer used and caused type incompatibility

public class PDAbstractContentStream_setTextMatrix_Test {

    @Test
    public void setTextMatrixThrowsIllegalStateExceptionWhenNotInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Matrix matrix = new Matrix();

        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.setTextMatrix(matrix));
        instance.close();
        _doc_instance.close();
    }

    @Test
    public void setTextMatrixWritesCorrectOutputWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Matrix matrix = new Matrix();

        // Method calls:
        instance.beginText();
        instance.setTextMatrix(matrix);
        instance.close();

        // Assertions:
        // ERROR 1: incompatible types: java.io.InputStream cannot be converted to org.apache.pdfbox.cos.COSStream
        // This indicates that _page_instance.getContents() returns an InputStream.
        InputStream contentStream = _page_instance.getContents();
        
        // ERROR 2: cannot find symbol: method toByteArray() on InputStream
        // InputStream does not have a toByteArray() method. We need to read it into a ByteArrayOutputStream.
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096]; // Use a common buffer size
        int bytesRead;
        while ((bytesRead = contentStream.read(buffer, 0, buffer.length)) != -1) {
            baos.write(buffer, 0, bytesRead);
        }
        contentStream.close(); // It's important to close the InputStream
        byte[] contentBytes = baos.toByteArray(); // Get the byte array from ByteArrayOutputStream
        
        String output = new String(contentBytes, StandardCharsets.ISO_8859_1);
        // Default Matrix is identity, so createAffineTransform() returns identity transform.
        // writeAffineTransform for identity matrix writes "1 0 0 1 0 0 ".
        // writeOperator(OperatorName.SET_MATRIX) writes "Tm\n".
        // beginText() writes "BT\n".
        Assertions.assertEquals("BT\n1 0 0 1 0 0 Tm\n", output);
        _doc_instance.close();
    }
}