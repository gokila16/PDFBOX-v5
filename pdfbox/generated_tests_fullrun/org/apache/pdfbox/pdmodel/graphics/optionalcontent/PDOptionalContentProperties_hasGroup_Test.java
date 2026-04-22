package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDOptionalContentProperties_hasGroup_Test {

    @Test
    void hasGroup_emptyLayers_returnsFalse() throws Exception {
        // Setup:
        PDOptionalContentProperties instance = new PDOptionalContentProperties();
        String groupName = "test";

        // Method calls:
        boolean result = instance.hasGroup(groupName);

        // Assertions:
        Assertions.assertFalse(result);
    }
}