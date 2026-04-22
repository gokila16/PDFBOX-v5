package org.apache.pdfbox.pdmodel.graphics;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.graphics.form.PDTransparencyGroup;
import org.apache.pdfbox.pdmodel.graphics.ps.PDPostScriptXObject;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.PDStream;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PDXObject_createXObject_Test {

    @Test
    void testCreateImageXObject() throws IOException {
        // Arrange
        COSStream imageStream = new COSStream();
        imageStream.setName(COSName.SUBTYPE, COSName.IMAGE);
        PDResources resources = new PDResources();

        // Act
        PDXObject xObject = PDXObject.createXObject(imageStream, resources);

        // Assert
        assertNotNull(xObject);
        assertTrue(xObject instanceof PDImageXObject, "Expected a PDImageXObject instance.");
    }

    @Test
    void testCreateFormXObject() throws IOException {
        // Arrange
        COSStream formStream = new COSStream();
        formStream.setName(COSName.SUBTYPE, COSName.FORM);
        PDResources resources = new PDResources();

        // Act
        PDXObject xObject = PDXObject.createXObject(formStream, resources);

        // Assert
        assertNotNull(xObject);
        assertTrue(xObject instanceof PDFormXObject, "Expected a PDFormXObject instance.");
    }

    @Test
    void testCreateTransparencyGroup() throws IOException {
        // Arrange
        COSStream transparencyStream = new COSStream();
        transparencyStream.setName(COSName.SUBTYPE, COSName.FORM);
        COSDictionary groupDictionary = new COSDictionary();
        groupDictionary.setItem(COSName.S, COSName.TRANSPARENCY);
        transparencyStream.setItem(COSName.GROUP, groupDictionary);
        PDResources resources = new PDResources();

        // Act
        PDXObject xObject = PDXObject.createXObject(transparencyStream, resources);

        // Assert
        assertNotNull(xObject);
        assertTrue(xObject instanceof PDTransparencyGroup, "Expected a PDTransparencyGroup instance.");
    }

    @Test
    void testCreatePostScriptXObject() throws IOException {
        // Arrange
        COSStream psStream = new COSStream();
        psStream.setName(COSName.SUBTYPE, COSName.PS);
        PDResources resources = new PDResources();

        // Act
        PDXObject xObject = PDXObject.createXObject(psStream, resources);

        // Assert
        assertNotNull(xObject);
        assertTrue(xObject instanceof PDPostScriptXObject, "Expected a PDPostScriptXObject instance.");
    }

    @Test
    void testCreateXObjectWithNullBase() throws IOException {
        // Arrange
        COSBase nullBase = null;
        PDResources resources = new PDResources();

        // Act
        PDXObject xObject = PDXObject.createXObject(nullBase, resources);

        // Assert
        assertNull(xObject, "Expected null when base is null.");
    }

    @Test
    void testCreateXObjectWithInvalidSubtype() {
        // Arrange
        COSStream invalidStream = new COSStream();
        invalidStream.setName(COSName.SUBTYPE, COSName.getPDFName("INVALID_SUBTYPE"));
        PDResources resources = new PDResources();

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            PDXObject.createXObject(invalidStream, resources);
        });
        assertEquals("Invalid XObject Subtype: INVALID_SUBTYPE", exception.getMessage());
    }
}