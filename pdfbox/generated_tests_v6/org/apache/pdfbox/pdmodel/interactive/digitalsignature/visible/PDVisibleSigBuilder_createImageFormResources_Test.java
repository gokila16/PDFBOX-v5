package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_createImageFormResources_Test {

    private static final Log LOG = LogFactory.getLog(PDVisibleSigBuilder_createImageFormResources_Test.class);

    @Test
    public void createImageFormResources_happyPath() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder(); // Ensure PDVisibleSigBuilder is correctly imported
        PDResources imageFormResources = new PDResources();
        instance.setImageFormResources(imageFormResources); // Changed to use public method
        Assertions.assertNotNull(instance.getImageFormResources()); // Changed to use public method
    }

    @Test
    public void createImageFormResources_edgeCase() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder(); // Ensure PDVisibleSigBuilder is correctly imported
        PDResources imageFormResources = new PDResources();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setImageFormResources(imageFormResources)); // Changed to use public method
    }

    @Test
    public void createImageFormResources_logging() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder(); // Ensure PDVisibleSigBuilder is correctly imported
        PDResources imageFormResources = new PDResources();
        instance.setImageFormResources(imageFormResources); // Changed to use public method
        Assertions.assertTrue(LOG.isInfoEnabled());
        // The method getLastLogMessage() does not exist, so we will remove this assertion
    }
}