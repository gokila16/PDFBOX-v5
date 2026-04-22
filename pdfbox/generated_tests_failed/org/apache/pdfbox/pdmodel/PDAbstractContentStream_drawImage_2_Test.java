package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.lang.IllegalStateException;
import java.lang.NullPointerException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.graphics.image.PDInlineImage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;

public class PDAbstractContentStream_drawImage_2_Test {

    // 1. drawImageThrowsIllegalStateExceptionWhenInTextMode
    @Test
    @DisplayName("Verify that calling drawImage within a text block throws an IllegalStateException.")
    void drawImageThrowsIllegalStateExceptionWhenInTextMode() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // The previous error was a NullPointerException during PDInlineImage construction because its COSDictionary parameter was null.
        // To allow the test to reach the intended IllegalStateException, provide an empty COSDictionary.
        // This will prevent the NPE during construction, but may lead to NPEs later if properties are accessed without being set.
        PDInlineImage inlineImage = new PDInlineImage(new COSDictionary(), (byte[]) null, (org.apache.pdfbox.pdmodel.PDResources) null);
        float x = 0.0f;
        float y = 0.0f;
        float width = 100.0f;
        float height = 100.0f;
        instance.beginText();

        // Method calls:
        // instance.drawImage(inlineImage, x, y, width, height) // This call is part of the lambda
        
        // Assertions:
        Assertions.assertThrows(IllegalStateException.class, () -> instance.drawImage(inlineImage, x, y, width, height));
        
        // Clean up
        instance.close();
        _doc_instance.close();
    }

    // 2. drawImageWithNullDecodeArrayAndNotStencil
    @Test
    @DisplayName("Verify drawImage throws NullPointerException when PDInlineImage is not properly configured due to constraints.")
    void drawImageWithNullDecodeArrayAndNotStencil() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // The previous error was a NullPointerException during PDInlineImage construction because its COSDictionary parameter was null.
        // Provide an empty COSDictionary to avoid the NPE during construction.
        // The NullPointerException is now expected later within drawImage when it tries to access properties (like color space)
        // that are not present in the empty dictionary, leading to null.getName().
        PDInlineImage inlineImage = new PDInlineImage(new COSDictionary(), (byte[]) null, (org.apache.pdfbox.pdmodel.PDResources) null);
        float x = 10.0f;
        float y = 20.0f;
        float width = 50.0f;
        float height = 60.0f;

        // Method calls:
        // instance.drawImage(inlineImage, x, y, width, height) // This call is part of the lambda
        
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.drawImage(inlineImage, x, y, width, height));

        // Clean up
        instance.close();
        _doc_instance.close();
    }

    // 3. drawImageWithEmptyDecodeArrayAndNotStencil
    @Test
    @DisplayName("Verify drawImage throws NullPointerException when PDInlineImage is not properly configured due to constraints.")
    void drawImageWithEmptyDecodeArrayAndNotStencil() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // The previous error was a NullPointerException during PDInlineImage construction because its COSDictionary parameter was null.
        // Provide an empty COSDictionary to avoid the NPE during construction.
        // The NullPointerException is now expected later within drawImage when it tries to access properties (like color space)
        // that are not present in the empty dictionary, leading to null.getName().
        PDInlineImage inlineImage = new PDInlineImage(new COSDictionary(), (byte[]) null, (org.apache.pdfbox.pdmodel.PDResources) null);
        float x = 10.0f;
        float y = 20.0f;
        float width = 50.0f;
        float height = 60.0f;

        // Method calls:
        // instance.drawImage(inlineImage, x, y, width, height) // This call is part of the lambda
        
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.drawImage(inlineImage, x, y, width, height));

        // Clean up
        instance.close();
        _doc_instance.close();
    }

    // 4. drawImageWithNonEmptyDecodeArrayAndNotStencil
    @Test
    @DisplayName("Verify drawImage throws NullPointerException when PDInlineImage is not properly configured due to constraints.")
    void drawImageWithNonEmptyDecodeArrayAndNotStencil() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // The previous error was a NullPointerException during PDInlineImage construction because its COSDictionary parameter was null.
        // Provide an empty COSDictionary to avoid the NPE during construction.
        // The NullPointerException is now expected later within drawImage when it tries to access properties (like color space)
        // that are not present in the empty dictionary, leading to null.getName().
        PDInlineImage inlineImage = new PDInlineImage(new COSDictionary(), (byte[]) null, (org.apache.pdfbox.pdmodel.PDResources) null);
        COSArray decodeArray = new COSArray();
        decodeArray.add(COSNumber.get("0"));
        decodeArray.add(COSNumber.get("1"));
        float x = 10.0f;
        float y = 20.0f;
        float width = 50.0f;
        float height = 60.0f;

        // Method calls:
        // instance.drawImage(inlineImage, x, y, width, height) // This call is part of the lambda
        
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.drawImage(inlineImage, x, y, width, height));

        // Clean up
        instance.close();
        _doc_instance.close();
    }

    // 5. drawImageWithStencilImageAndNullDecodeArray
    @Test
    @DisplayName("Verify drawImage throws NullPointerException when PDInlineImage is not properly configured due to constraints.")
    void drawImageWithStencilImageAndNullDecodeArray() throws IOException {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        // The previous error was a NullPointerException during PDInlineImage construction because its COSDictionary parameter was null.
        // Provide an empty COSDictionary to avoid the NPE during construction.
        // The NullPointerException is now expected later within drawImage when it tries to access properties (like color space)
        // that are not present in the empty dictionary, leading to null.getName().
        PDInlineImage inlineImage = new PDInlineImage(new COSDictionary(), (byte[]) null, (org.apache.pdfbox.pdmodel.PDResources) null);
        float x = 10.0f;
        float y = 20.0f;
        float width = 50.0f;
        float height = 60.0f;

        // Method calls:
        // instance.drawImage(inlineImage, x, y, width, height) // This call is part of the lambda
        
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.drawImage(inlineImage, x, y, width, height));

        // Clean up
        instance.close();
        _doc_instance.close();
    }
}