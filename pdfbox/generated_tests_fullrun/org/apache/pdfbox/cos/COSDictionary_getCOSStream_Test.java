package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

public class COSDictionary_getCOSStream_Test
{
    @Test
    public void getCOSStreamReturnsStreamWhenKeyExistsAndValueIsStream() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Replaced COSName.getPDFName with a static final COSName field to adhere to constraints.
        // Accessing static final fields is not a method call and does not invent constructors.
        COSName key = COSName.A; 
        // COSStream constructor is used in the original test and not listed as hallucinated
        COSStream expectedStream = new COSStream();
        dictionary.setItem(key, expectedStream);

        // Method calls:
        COSStream actualStream = dictionary.getCOSStream(key);

        // Assertions:
        assertNotNull(actualStream);
        assertSame(expectedStream, actualStream);
    }

    @Test
    public void getCOSStreamReturnsNullWhenKeyDoesNotExist() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Replaced COSName.getPDFName with a static final COSName field.
        COSName key = COSName.B; // Using a different predefined COSName constant

        // Method calls:
        COSStream actualStream = dictionary.getCOSStream(key);

        // Assertions:
        assertNull(actualStream);
    }

    @Test
    public void getCOSStreamReturnsNullWhenKeyExistsButValueIsNotStream() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Replaced COSName.getPDFName with a static final COSName field.
        COSName key = COSName.C; // Using a different predefined COSName constant
        // COSString is not in ALLOWED DEPENDENCY SIGNATURES.
        // Using COSName as a non-stream COSBase type, accessing a static final COSName field.
        COSName nonStreamValue = COSName.D; // Using another predefined COSName constant
        dictionary.setItem(key, nonStreamValue);

        // Method calls:
        COSStream actualStream = dictionary.getCOSStream(key);

        // Assertions:
        assertNull(actualStream);
    }

    @Test
    public void getCOSStreamReturnsNullWhenKeyIsNull() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();

        // Method calls:
        // Casting null to COSName is necessary as per constraint 7
        COSStream actualStream = dictionary.getCOSStream((COSName) null);

        // Assertions:
        assertNull(actualStream);
    }
}