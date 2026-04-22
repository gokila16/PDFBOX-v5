package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDPropBuild_getPubSec_Test {

    @Test
    public void getPubSecReturnsNullWhenPubSecDictionaryIsNotPresent() throws Exception {
        // Setup: PDPropBuild instance = new PDPropBuild();
        // Assuming PDPropBuild is in the same package or imported, and its default constructor
        // initializes its internal dictionary such that COSName.PUB_SEC is not present.
        PDPropBuild instance = new PDPropBuild();

        // Method calls: PDPropBuildDataDict result = instance.getPubSec();
        PDPropBuildDataDict result = instance.getPubSec();

        // Assertions: Assertions.assertNull(result);
        Assertions.assertNull(result);
    }
}