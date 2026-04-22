package org.apache.pdfbox.pdfwriter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;

class ContentStreamWriter_writeTokens_1_Test
{
    @Test
    void writeTokens_nullList_throwsNullPointerException()
    {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ContentStreamWriter writer = new ContentStreamWriter(baos);
        List<?> tokens = null;
        Assertions.assertThrows(NullPointerException.class, () -> writer.writeTokens(tokens));
    }

    @Test
    void writeTokens_emptyList_writesNothing() throws IOException
    {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ContentStreamWriter writer = new ContentStreamWriter(baos);
        List<Object> tokens = new ArrayList<>();
        writer.writeTokens(tokens);
        Assertions.assertEquals(0, baos.size());
    }

    @Test
    void writeTokens_singleToken_writesTokenSuccessfully() throws IOException
    {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ContentStreamWriter writer = new ContentStreamWriter(baos);
        COSName token = COSName.getPDFName("TestToken");
        List<COSName> tokens = new ArrayList<>();
        tokens.add(token);
        writer.writeTokens(tokens);
        Assertions.assertTrue(baos.size() > 0);
        String output = new String(baos.toByteArray(), StandardCharsets.US_ASCII);
        Assertions.assertTrue(output.contains("/TestToken"));
    }

    @Test
    void writeTokens_multipleTokens_writesAllTokensSuccessfully() throws IOException
    {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ContentStreamWriter writer = new ContentStreamWriter(baos);
        COSName token1 = COSName.getPDFName("First");
        COSInteger token2 = COSInteger.get(123);
        COSName token3 = COSName.getPDFName("Last");
        List<Object> tokens = new ArrayList<>();
        tokens.add(token1);
        tokens.add(token2);
        tokens.add(token3);
        writer.writeTokens(tokens);
        Assertions.assertTrue(baos.size() > 0);
        String output = new String(baos.toByteArray(), StandardCharsets.US_ASCII);
        Assertions.assertTrue(output.contains("/First"));
        Assertions.assertTrue(output.contains("123"));
        Assertions.assertTrue(output.contains("/Last"));
        Assertions.assertTrue(output.indexOf("/First") < output.indexOf("123"));
        Assertions.assertTrue(output.indexOf("123") < output.indexOf("/Last"));
    }

    @Test
    void writeTokens_ioExceptionDuringWrite_throwsIOException()
    {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try
        {
            baos.close(); // Closing the stream will cause subsequent writes to fail
        }
        catch (IOException e)
        {
            // This close might throw an IOException, but we want the writeTokens to throw it.
            // For testing purposes, we proceed assuming the stream is now in a closed state.
        }
        ContentStreamWriter writer = new ContentStreamWriter(baos);
        COSName token = COSName.getPDFName("Faulty");
        List<COSName> tokens = new ArrayList<>();
        tokens.add(token);
        Assertions.assertThrows(IOException.class, () -> writer.writeTokens(tokens));
    }
}