package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class COSName_clearResources_Test {

    @Test
    public void clearResourcesExecutesSuccessfully() throws Exception {
        // Setup: none as per plan
        
        // Method calls and Assertions as per plan
        Assertions.assertDoesNotThrow(() -> COSName.clearResources());
    }
}