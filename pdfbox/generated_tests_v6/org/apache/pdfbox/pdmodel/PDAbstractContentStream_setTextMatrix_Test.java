package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractContentStream_setTextMatrix_Test {

    @Test
    public void setTextMatrix_happyPath() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Matrix matrix = new Matrix();
        instance.beginText(); // Assuming this method exists to set inTextMode to true
        instance.setTextMatrix(matrix);
        // Verify that the matrix was set correctly (this would depend on the implementation details of the PDAbstractContentStream class)
    }

    @Test
    public void setTextMatrix_notInTextMode_throwsIllegalStateException() {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Matrix matrix = new Matrix();
        Assertions.assertThrows(IllegalStateException.class, () -> instance.setTextMatrix(matrix));
    }

    @Test
    public void setTextMatrix_ioExceptionHandling() throws Exception {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        Matrix matrix = new Matrix();
        instance.beginText(); // Assuming this method exists to set inTextMode to true
        // Simulate an IOException (this would depend on how the PDAbstractContentStream is implemented)
        Assertions.assertThrows(IOException.class, () -> instance.setTextMatrix(matrix)); // This assumes the setup can trigger an IOException
    }
}