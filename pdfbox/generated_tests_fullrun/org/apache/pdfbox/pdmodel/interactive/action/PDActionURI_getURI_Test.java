package org.apache.pdfbox.pdmodel.interactive.action;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDActionURI_getURI_Test
{
    @Test
    public void getURI_returnsNullWhenURINotPresent() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDActionURI action = new PDActionURI(dictionary);

        // Method calls:
        String result = action.getURI();

        // Assertions:
        assertEquals(null, result);
    }

    @Test
    public void getURI_returnsNullWhenURIIsNotCOSString() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.URI, COSName.A);
        PDActionURI action = new PDActionURI(dictionary);

        // Method calls:
        String result = action.getURI();

        // Assertions:
        assertEquals(null, result);
    }

    @Test
    public void getURI_decodesUTF16BE() throws Exception
    {
        // Setup:
        String expected = "Hello World – UTF-16 BE";
        byte[] utf16beBytes = expected.getBytes(StandardCharsets.UTF_16BE);
        byte[] bom = {(byte)0xFE, (byte)0xFF};
        byte[] combined = new byte[bom.length + utf16beBytes.length];
        System.arraycopy(bom, 0, combined, 0, bom.length);
        System.arraycopy(utf16beBytes, 0, combined, bom.length, utf16beBytes.length);
        StringBuilder sb = new StringBuilder();
        for (byte b : combined) { sb.append(String.format("%02X", b)); }
        String hexString = sb.toString();
        COSString cosString = COSString.parseHex(hexString);
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.URI, cosString);
        PDActionURI action = new PDActionURI(dictionary);

        // Method calls:
        String result = action.getURI();

        // Assertions:
        assertEquals(expected, result);
    }

    @Test
    public void getURI_decodesUTF16LE() throws Exception
    {
        // Setup:
        String expected = "Hello World – UTF-16 LE";
        byte[] utf16leBytes = expected.getBytes(StandardCharsets.UTF_16LE);
        byte[] bom = {(byte)0xFF, (byte)0xFE};
        byte[] combined = new byte[bom.length + utf16leBytes.length];
        System.arraycopy(bom, 0, combined, 0, bom.length);
        System.arraycopy(utf16leBytes, 0, combined, bom.length, utf16leBytes.length);
        StringBuilder sb = new StringBuilder();
        for (byte b : combined) { sb.append(String.format("%02X", b)); }
        String hexString = sb.toString();
        COSString cosString = COSString.parseHex(hexString);
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.URI, cosString);
        PDActionURI action = new PDActionURI(dictionary);

        // Method calls:
        String result = action.getURI();

        // Assertions:
        assertEquals(expected, result);
    }

    @Test
    public void getURI_decodesUTF8WithoutBOM() throws Exception
    {
        // Setup:
        String expected = "Hello World – UTF-8";
        byte[] utf8Bytes = expected.getBytes(StandardCharsets.UTF_8);
        StringBuilder sb = new StringBuilder();
        for (byte b : utf8Bytes) { sb.append(String.format("%02X", b)); }
        String hexString = sb.toString();
        COSString cosString = COSString.parseHex(hexString);
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.URI, cosString);
        PDActionURI action = new PDActionURI(dictionary);

        // Method calls:
        String result = action.getURI();

        // Assertions:
        assertEquals(expected, result);
    }

    @Test
    public void getURI_decodesASCIIWithoutBOM() throws Exception
    {
        // Setup:
        String expected = "Hello World - ASCII";
        byte[] asciiBytes = expected.getBytes(StandardCharsets.US_ASCII);
        StringBuilder sb = new StringBuilder();
        for (byte b : asciiBytes) { sb.append(String.format("%02X", b)); }
        String hexString = sb.toString();
        COSString cosString = COSString.parseHex(hexString);
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.URI, cosString);
        PDActionURI action = new PDActionURI(dictionary);

        // Method calls:
        String result = action.getURI();

        // Assertions:
        assertEquals(expected, result);
    }

    @Test
    public void getURI_decodesShortStringWithoutBOM() throws Exception
    {
        // Setup:
        String expected = "A";
        byte[] bytes = expected.getBytes(StandardCharsets.UTF_8);
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) { sb.append(String.format("%02X", b)); }
        String hexString = sb.toString();
        COSString cosString = COSString.parseHex(hexString);
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.URI, cosString);
        PDActionURI action = new PDActionURI(dictionary);

        // Method calls:
        String result = action.getURI();

        // Assertions:
        assertEquals(expected, result);
    }

    @Test
    public void getURI_decodesEmptyString() throws Exception
    {
        // Setup:
        String expected = "";
        String hexString = ""; // Empty byte array results in empty hex string
        COSString cosString = COSString.parseHex(hexString);
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.URI, cosString);
        PDActionURI action = new PDActionURI(dictionary);

        // Method calls:
        String result = action.getURI();

        // Assertions:
        assertEquals(expected, result);
    }
}