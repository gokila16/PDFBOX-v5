package org.apache.pdfbox.pdmodel.common.function;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.apache.pdfbox.pdmodel.common.function.PDFunctionType0;
import org.apache.pdfbox.pdmodel.common.function.PDFunctionTypeIdentity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDFunction_create_Test
{
    @Test
    void createWithIdentityCOSName() throws IOException
    {
        // Setup: COSBase function = COSName.IDENTITY;
        COSBase function = COSName.IDENTITY;

        // Method calls: PDFunction pdFunction = PDFunction.create(function);
        PDFunction pdFunction = PDFunction.create(function);

        // Assertions: assertNotNull(pdFunction); assertInstanceOf(PDFunctionTypeIdentity.class, pdFunction);
        assertNotNull(pdFunction);
        assertInstanceOf(PDFunctionTypeIdentity.class, pdFunction);
    }

    @Test
    void createWithCOSObjectWrappingEmptyCOSDictionary() throws IOException
    {
        // Setup:
        // COSDictionary dictionary = new COSDictionary();
        // COSObject function = new COSObject(dictionary);
        COSDictionary dictionary = new COSDictionary();
        COSObject function = new COSObject(dictionary);

        // Method calls: PDFunction pdFunction = PDFunction.create(function);
        PDFunction pdFunction = PDFunction.create(function);

        // Assertions: assertNotNull(pdFunction); assertInstanceOf(PDFunctionType0.class, pdFunction);
        assertNotNull(pdFunction);
        assertInstanceOf(PDFunctionType0.class, pdFunction);
    }

    @Test
    void createWithDirectEmptyCOSDictionary() throws IOException
    {
        // Setup: COSDictionary function = new COSDictionary();
        COSDictionary function = new COSDictionary();

        // Method calls: PDFunction pdFunction = PDFunction.create(function);
        PDFunction pdFunction = PDFunction.create(function);

        // Assertions: assertNotNull(pdFunction); assertInstanceOf(PDFunctionType0.class, pdFunction);
        assertNotNull(pdFunction);
        assertInstanceOf(PDFunctionType0.class, pdFunction);
    }

    @Test
    void createWithNullCOSBaseThrowsIOException() throws Exception
    {
        // Setup: COSBase function = (COSBase) null;
        COSBase function = (COSBase) null;

        // Method calls: IOException thrown = assertThrows(IOException.class, () -> PDFunction.create(function));
        IOException thrown = assertThrows(IOException.class, () -> PDFunction.create(function));

        // Assertions: assertEquals("Error: Function must be a Dictionary, but is (null)", thrown.getMessage());
        assertEquals("Error: Function must be a Dictionary, but is (null)", thrown.getMessage());
    }

    @Test
    void createWithCOSArrayThrowsIOException() throws Exception
    {
        // Setup: COSArray function = new COSArray();
        COSArray function = new COSArray();

        // Method calls: IOException thrown = assertThrows(IOException.class, () -> PDFunction.create(function));
        IOException thrown = assertThrows(IOException.class, () -> PDFunction.create(function));

        // Assertions: assertEquals("Error: Function must be a Dictionary, but is COSArray", thrown.getMessage());
        assertEquals("Error: Function must be a Dictionary, but is COSArray", thrown.getMessage());
    }

    @Test
    void createWithCOSObjectWrappingCOSArrayThrowsIOException() throws Exception
    {
        // Setup:
        // COSArray array = new COSArray();
        // COSObject function = new COSObject(array);
        COSArray array = new COSArray();
        COSObject function = new COSObject(array);

        // Method calls: IOException thrown = assertThrows(IOException.class, () -> PDFunction.create(function));
        IOException thrown = assertThrows(IOException.class, () -> PDFunction.create(function));

        // Assertions: assertEquals("Error: Function must be a Dictionary, but is COSArray", thrown.getMessage());
        assertEquals("Error: Function must be a Dictionary, but is COSArray", thrown.getMessage());
    }
}