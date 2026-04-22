package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDResources;

// NOTE: This test assumes the existence of public getters
// `getPDVisibleSigResourcesHolder()` in `PDVisibleSigBuilder`
// and `getInnerFormResources()` in `PDVisibleSigResourcesHolder`
// as explicitly stated in the test plan's setup and assertions.
// Without these public getters, the test cannot verify the state change
// as required by the plan, and would not compile.
// The actual implementation of PDVisibleSigBuilder and PDVisibleSigResourcesHolder
// must provide these methods for this test to be functional.

public class PDVisibleSigBuilder_createInnerFormResource_Test {

    @Test
    void createInnerFormResource_setsNewPDResourcesToPdfStructure() throws Exception {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();

        // Method calls:
        instance.createInnerFormResource();

        // Assertions:
        // Assuming PDVisibleSigBuilder has a public method `getPDVisibleSigResourcesHolder()`
        // that returns the internal `pdfStructure` instance.
        PDVisibleSigResourcesHolder resourcesHolder = instance.getPDVisibleSigResourcesHolder();

        // Assuming PDVisibleSigResourcesHolder has a public method `getInnerFormResources()`
        // that returns the `PDResources` object set by the method under test.
        PDResources actualInnerFormResources = resourcesHolder.getInnerFormResources();

        Assertions.assertNotNull(actualInnerFormResources);
        Assertions.assertTrue(actualInnerFormResources instanceof PDResources);
    }
}