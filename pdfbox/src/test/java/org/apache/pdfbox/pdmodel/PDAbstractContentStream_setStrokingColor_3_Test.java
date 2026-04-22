package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_setStrokingColor_3_Test {

    @Test
    void setStrokingColor_validGrayValueZero_noException() throws IOException {
        // Scenario: Verifies that setting the stroking color to 0.0f (lower boundary) does not throw an exception.
        // Covers branches: Branch 1 (not-taken path), Branch 3, Branch 4, Branch 5
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float g = 0.0f;
        // Method calls:
        // instance.setStrokingColor(g); // This call is part of the assertion lambda
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(g));
        _doc_instance.close(); // Clean up resources
    }

    @Test
    void setStrokingColor_validGrayValueOne_noException() throws IOException {
        // Scenario: Verifies that setting the stroking color to 1.0f (upper boundary) does not throw an exception.
        // Covers branches: Branch 1 (not-taken path), Branch 3, Branch 4, Branch 5
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float g = 1.0f;
        // Method calls:
        // instance.setStrokingColor(g); // This call is part of the assertion lambda
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(g));
        _doc_instance.close(); // Clean up resources
    }

    @Test
    void setStrokingColor_validGrayValueMidRange_noException() throws IOException {
        // Scenario: Verifies that setting the stroking color to a mid-range value (0.5f) does not throw an exception.
        // Covers branches: Branch 1 (not-taken path), Branch 3, Branch 4, Branch 5
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float g = 0.5f;
        // Method calls:
        // instance.setStrokingColor(g); // This call is part of the assertion lambda
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.setStrokingColor(g));
        _doc_instance.close(); // Clean up resources
    }

    @Test
    void setStrokingColor_invalidGrayValueNegative_throwsIllegalArgumentException() throws IOException {
        // Scenario: Verifies that setting the stroking color to a negative value throws `IllegalArgumentException`.
        // Covers branches: Branch 1 (taken path), Branch 2
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float g = -0.1f;
        // Method calls:
        // instance.setStrokingColor(g); // This call is part of the assertion lambda
        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(g));
        _doc_instance.close(); // Clean up resources
    }

    @Test
    void setStrokingColor_invalidGrayValueGreaterThanOne_throwsIllegalArgumentException() throws IOException {
        // Scenario: Verifies that setting the stroking color to a value greater than 1.0f throws `IllegalArgumentException`.
        // Covers branches: Branch 1 (taken path), Branch 2
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        float g = 1.1f;
        // Method calls:
        // instance.setStrokingColor(g); // This call is part of the assertion lambda
        // Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setStrokingColor(g));
        _doc_instance.close(); // Clean up resources
    }
}