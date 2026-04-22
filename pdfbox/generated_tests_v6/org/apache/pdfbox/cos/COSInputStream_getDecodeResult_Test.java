package org.apache.pdfbox.cos;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.filter.DecodeResult;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSInputStream_getDecodeResult_Test {

    private final List<DecodeResult> decodeResults = new ArrayList<>();
    private final COSInputStream receiver = new COSInputStream(new InputStream() {}, decodeResults); // Corrected constructor call

    @Test
    void getDecodeResultReturnsDefaultWhenEmpty() throws Exception {
        DecodeResult decodeResult = receiver.getDecodeResult();
        Assertions.assertEquals(DecodeResult.createDefault(), decodeResult);
    }

    @Test
    void getDecodeResultReturnsLastResultWhenNotEmpty() throws Exception {
        DecodeResult result1 = new DecodeResult(new COSDictionary()); // Construct a valid DecodeResult
        DecodeResult result2 = new DecodeResult(new COSDictionary()); // Construct a valid DecodeResult
        decodeResults.add(result1);
        decodeResults.add(result2);
        DecodeResult decodeResult = receiver.getDecodeResult();
        Assertions.assertEquals(result2, decodeResult);
    }

    @Test
    void getDecodeResultThrowsExceptionWhenNull() throws Exception {
        COSInputStream nullReceiver = null; // receiver is null
        Assertions.assertThrows(NullPointerException.class, () -> nullReceiver.getDecodeResult());
    }
}