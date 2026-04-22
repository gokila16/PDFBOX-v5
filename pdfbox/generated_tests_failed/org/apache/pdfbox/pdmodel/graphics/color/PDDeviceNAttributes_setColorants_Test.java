package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSDictionaryMap;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PDDeviceNAttributes_setColorants_Test {

    @Test
    @DisplayName("setColorantsWithNullMap: Verify that calling setColorants with a null map correctly sets the COLORANTS item to null in the internal dictionary.")
    void setColorantsWithNullMap() throws Exception {
        // Setup:
        PDDeviceNAttributes instance = new PDDeviceNAttributes();
        Map<String, PDColorSpace> colorants = null;

        // Method calls:
        instance.setColorants(colorants);
        // Verification using the public API method getColorants()
        Map<String, PDColorSpace> result = instance.getColorants();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    @DisplayName("setColorantsWithEmptyMap: Verify that calling setColorants with an empty map correctly sets the COLORANTS item to a non-null, empty COSDictionary.")
    void setColorantsWithEmptyMap() throws Exception {
        // Setup:
        PDDeviceNAttributes instance = new PDDeviceNAttributes();
        Map<String, PDColorSpace> colorants = new HashMap<>();

        // Method calls:
        instance.setColorants(colorants);
        // Verification using the public API method getColorants()
        Map<String, PDColorSpace> result = instance.getColorants();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("setColorantsWithMapContainingNullValues: Verify that calling setColorants with a map containing null PDColorSpace values correctly sets the COLORANTS item to a non-null COSDictionary.")
    void setColorantsWithMapContainingNullValues() throws Exception {
        // Setup:
        PDDeviceNAttributes instance = new PDDeviceNAttributes();
        Map<String, PDColorSpace> colorants = new HashMap<>();
        // PDColorSpace cannot be constructed, so adding a null value to the map.
        colorants.put("TestColorant", null);

        // Method calls:
        instance.setColorants(colorants);
        // Verification using the public API method getColorants()
        Map<String, PDColorSpace> result = instance.getColorants();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());
        Assertions.assertTrue(result.containsKey("TestColorant"));
        Assertions.assertNull(result.get("TestColorant"));
    }
}