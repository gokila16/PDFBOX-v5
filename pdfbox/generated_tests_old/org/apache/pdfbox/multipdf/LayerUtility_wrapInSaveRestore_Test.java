package org.apache.pdfbox.multipdf;

import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.COSArray;
import org.apache.pdfbox.pdmodel.common.COSBase;
import org.apache.pdfbox.pdmodel.common.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSName;
import org.apache.pdfbox.pdmodel.common.COSStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

class LayerUtility_wrapInSaveRestore_Test {

    @Test
    void testWrapInSaveRestore_withCOSStreamContents() throws IOException {
        // Arrange
        PDDocument document = new PDDocument();
        PDPage testPage = new PDPage();
        document.addPage(testPage);
        
        // Create a COSStream to simulate existing contents
        COSStream existingContentsStream = document.getDocument().createCOSStream();
        try (OutputStream outputStream = existingContentsStream.createOutputStream()) {
            outputStream.write("Existing content".getBytes(StandardCharsets.ISO_8859_1));
        }
        
        // Set the existing contents to the page
        COSDictionary pageDictionary = testPage.getCOSObject();
        pageDictionary.setItem(COSName.CONTENTS, existingContentsStream);
        
        // Act
        LayerUtility layerUtility = new LayerUtility(document);
        layerUtility.wrapInSaveRestore(testPage);
        
        // Assert
        COSBase updatedContents = pageDictionary.getDictionaryObject(COSName.CONTENTS);
        assertTrue(updatedContents instanceof COSArray, "The contents should be a COSArray after wrapping.");
        
        COSArray contentsArray = (COSArray) updatedContents;
        assertTrue(contentsArray.size() == 3, "The contents array should contain three elements: save, existing, restore.");
        assertTrue(contentsArray.get(0) instanceof COSStream, "The first element should be a COSStream for save graphics state.");
        assertTrue(contentsArray.get(1) == existingContentsStream, "The second element should be the existing contents stream.");
        assertTrue(contentsArray.get(2) instanceof COSStream, "The third element should be a COSStream for restore graphics state.");
        
        // Clean up
        document.close();
    }

    @Test
    void testWrapInSaveRestore_withCOSArrayContents() throws IOException {
        // Arrange
        PDDocument document = new PDDocument();
        PDPage testPage = new PDPage();
        document.addPage(testPage);
        
        // Create a COSArray to simulate existing contents
        COSArray existingContentsArray = new COSArray();
        existingContentsArray.add(document.getDocument().createCOSStream());
        existingContentsArray.add(document.getDocument().createCOSStream());
        
        // Set the existing contents to the page
        COSDictionary pageDictionary = testPage.getCOSObject();
        pageDictionary.setItem(COSName.CONTENTS, existingContentsArray);
        
        // Act
        LayerUtility layerUtility = new LayerUtility(document);
        layerUtility.wrapInSaveRestore(testPage);
        
        // Assert
        COSBase updatedContents = pageDictionary.getDictionaryObject(COSName.CONTENTS);
        assertTrue(updatedContents instanceof COSArray, "The contents should be a COSArray after wrapping.");
        
        COSArray contentsArray = (COSArray) updatedContents;
        assertTrue(contentsArray.size() == 4, "The contents array should contain four elements: save, existing1, existing2, restore.");
        
        assertTrue(contentsArray.get(0) instanceof COSStream, "The first element should be a COSStream for save graphics state.");
        assertTrue(contentsArray.get(3) instanceof COSStream, "The fourth element should be a COSStream for restore graphics state.");
        
        // Clean up
        document.close();
    }
}