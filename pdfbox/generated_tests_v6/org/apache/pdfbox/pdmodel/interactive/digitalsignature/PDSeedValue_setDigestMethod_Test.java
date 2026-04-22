package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

public class PDSeedValue_setDigestMethod_Test {

    @Test
    public void validDigestMethods() throws Exception {
        PDSeedValue instance = new PDSeedValue();
        List<String> digestMethod = new ArrayList<>(Arrays.asList("SHA1", "SHA256"));
        instance.setDigestMethod(digestMethod);
    }

    @Test
    public void invalidDigestMethod() throws Exception {
        PDSeedValue instance = new PDSeedValue();
        List<String> digestMethod = new ArrayList<>(Collections.singletonList("INVALID_DIGEST"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setDigestMethod(digestMethod));
    }

    @Test
    public void emptyDigestMethod() throws Exception {
        PDSeedValue instance = new PDSeedValue();
        List<String> digestMethod = new ArrayList<>();
        instance.setDigestMethod(digestMethod);
    }
}