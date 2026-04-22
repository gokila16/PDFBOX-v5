package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.font.PDType3CharProc;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType3CharProc_getWidth_Test
{
    @Test
    public void getWidth_d0OperatorWithNumberArgument_returnsWidth() throws IOException
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSStream cosStream = new COSStream(dictionary);
        OutputStream os = cosStream.createOutputStream();
        os.write("100 d0".getBytes(StandardCharsets.US_ASCII));
        os.close();
        PDType3CharProc instance = new PDType3CharProc(null, cosStream);

        // Method calls:
        float result = instance.getWidth();

        // Assertions:
        Assertions.assertEquals(100.0f, result);
    }

    @Test
    public void getWidth_d1OperatorWithNumberArgument_returnsWidth() throws IOException
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSStream cosStream = new COSStream(dictionary);
        OutputStream os = cosStream.createOutputStream();
        os.write("250 d1".getBytes(StandardCharsets.US_ASCII));
        os.close();
        PDType3CharProc instance = new PDType3CharProc(null, cosStream);

        // Method calls:
        float result = instance.getWidth();

        // Assertions:
        Assertions.assertEquals(250.0f, result);
    }

    @Test
    public void getWidth_d0OperatorWithoutArguments_throwsIOException() throws IOException
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSStream cosStream = new COSStream(dictionary);
        OutputStream os = cosStream.createOutputStream();
        os.write("d0".getBytes(StandardCharsets.US_ASCII));
        os.close();
        PDType3CharProc instance = new PDType3CharProc(null, cosStream);

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.getWidth());
    }

    @Test
    public void getWidth_multipleArgumentsBeforeOperator_returnsWidth() throws IOException
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSStream cosStream = new COSStream(dictionary);
        OutputStream os = cosStream.createOutputStream();
        os.write("10 20 30 150 d0".getBytes(StandardCharsets.US_ASCII));
        os.close();
        PDType3CharProc instance = new PDType3CharProc(null, cosStream);

        // Method calls:
        float result = instance.getWidth();

        // Assertions:
        Assertions.assertEquals(150.0f, result);
    }

    @Test
    public void getWidth_emptyStream_throwsIOException() throws IOException
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSStream cosStream = new COSStream(dictionary);
        OutputStream os = cosStream.createOutputStream();
        os.close();
        PDType3CharProc instance = new PDType3CharProc(null, cosStream);

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.getWidth());
    }

    @Test
    public void getWidth_streamWithOnlyNonOperatorTokens_throwsIOException() throws IOException
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSStream cosStream = new COSStream(dictionary);
        OutputStream os = cosStream.createOutputStream();
        os.write("10 20 /Name /AnotherName".getBytes(StandardCharsets.US_ASCII));
        os.close();
        PDType3CharProc instance = new PDType3CharProc(null, cosStream);

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.getWidth());
    }

    @Test
    public void getWidth_operatorNotD0OrD1_throwsIOException() throws IOException
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSStream cosStream = new COSStream(dictionary);
        OutputStream os = cosStream.createOutputStream();
        os.write("100 m".getBytes(StandardCharsets.US_ASCII));
        os.close();
        PDType3CharProc instance = new PDType3CharProc(null, cosStream);

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.getWidth());
    }

    @Test
    public void getWidth_d0OperatorWithNonNumberArgument_throwsIOException() throws IOException
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSStream cosStream = new COSStream(dictionary);
        OutputStream os = cosStream.createOutputStream();
        os.write("/Name d0".getBytes(StandardCharsets.US_ASCII));
        os.close();
        PDType3CharProc instance = new PDType3CharProc(null, cosStream);

        // Method calls & Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.getWidth());
    }
}