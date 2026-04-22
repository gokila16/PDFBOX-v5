package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType0Font_readCode_Test
{
    @Test
    void readCodeThrowsIOExceptionWhenCMapIsNull() throws IOException
    {
        PDType0Font instance = new PDType0Font(new COSDictionary());
        InputStream in = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        
        // The third argument to assertThrows is the message displayed if the assertion fails,
        // not the expected message of the thrown exception.
        Assertions.assertThrows(IOException.class, () -> instance.readCode(in), "required cmap is null");

        if (in != null)
        {
            in.close();
        }
    }
}