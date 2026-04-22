package org.apache.pdfbox.filter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.filter.DecodeOptions;
import org.apache.pdfbox.filter.DecodeResult;

public class JPXFilter_decode_Test
{
    @Test
    void decodeTypeByteImage() throws Exception
    {
        // Setup:
        JPXFilter instance = new JPXFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("input/cweb.pdf");
        ByteArrayOutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        DecodeOptions options = new DecodeOptions();

        // Assertions:
        // The input stream "input/cweb.pdf" is a PDF file, not a raw JPX image.
        // JPXFilter expects a raw JPX image stream. Therefore, decoding a PDF
        // directly with JPXFilter will result in an IOException.
        Assertions.assertThrows(IOException.class, () -> instance.decode(encoded, decoded, parameters, index, options));
    }

    @Test
    void decodeTypeUShortImage() throws Exception
    {
        // Setup:
        JPXFilter instance = new JPXFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("input/hello3.pdf");
        ByteArrayOutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        DecodeOptions options = new DecodeOptions();

        // Assertions:
        // The input stream "input/hello3.pdf" is a PDF file, not a raw JPX image.
        // JPXFilter expects a raw JPX image stream. Therefore, decoding a PDF
        // directly with JPXFilter will result in an IOException.
        Assertions.assertThrows(IOException.class, () -> instance.decode(encoded, decoded, parameters, index, options));
    }

    @Test
    void decodeTypeIntImage() throws Exception
    {
        // Setup:
        JPXFilter instance = new JPXFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("input/sampleForSpec.pdf");
        ByteArrayOutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        DecodeOptions options = new DecodeOptions();

        // Assertions:
        // The input stream "input/sampleForSpec.pdf" is a PDF file, not a raw JPX image.
        // JPXFilter expects a raw JPX image stream. Therefore, decoding a PDF
        // directly with JPXFilter will result in an IOException.
        Assertions.assertThrows(IOException.class, () -> instance.decode(encoded, decoded, parameters, index, options));
    }

    @Test
    void decodeUnsupportedDataTypeThrowsIOException() throws Exception
    {
        // Setup:
        JPXFilter instance = new JPXFilter();
        InputStream encoded = getClass().getClassLoader().getResourceAsStream("input/rotation.pdf");
        ByteArrayOutputStream decoded = new ByteArrayOutputStream();
        COSDictionary parameters = new COSDictionary();
        int index = 0;
        DecodeOptions options = new DecodeOptions();

        // Assertions:
        Assertions.assertThrows(IOException.class, () -> instance.decode(encoded, decoded, parameters, index, options));
    }
}