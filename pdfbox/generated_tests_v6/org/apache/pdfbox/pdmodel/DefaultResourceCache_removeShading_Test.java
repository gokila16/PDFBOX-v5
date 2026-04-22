package org.apache.pdfbox.pdmodel;

import java.lang.ref.SoftReference;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DefaultResourceCache_removeShading_Test {

    @Test
    void removeShading_happyPath() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(/* COSBase */null);
        // Add shading to the cache to ensure it exists before removal
        PDShading shading = PDShading.create(/* COSDictionary */null); // Create a shading object
        instance.addShading(indirect, shading); // Assuming there's a method to add shading
        PDShading result = instance.removeShading(indirect);
        assertNotNull(result, "Expected shading to be removed successfully.");
    }

    @Test
    void removeShading_edgeCase() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(/* COSBase */null);
        // Add shading to the cache and set maxRemovals to a low value
        PDShading shading = PDShading.create(/* COSDictionary */null); // Create a shading object
        instance.addShading(indirect, shading); // Assuming there's a method to add shading
        // Call removeShading multiple times to reach maxRemovals
        for (int i = 0; i < instance.getMaxRemovals(); i++) {
            instance.removeShading(indirect);
        }
        PDShading result = instance.removeShading(indirect);
        assertNull(result, "Expected shading to be null after reaching max removals.");
    }

    @Test
    void removeShading_nullInput() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = null;
        assertThrows(NullPointerException.class, () -> instance.removeShading((COSObject) null));
    }
}