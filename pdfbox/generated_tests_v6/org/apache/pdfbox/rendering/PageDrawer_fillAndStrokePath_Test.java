package org.apache.pdfbox.rendering;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.geom.GeneralPath;

public class PageDrawer_fillAndStrokePath_Test {

    @Test
    public void fillAndStrokePath_happyPath() throws Exception {
        PageDrawerParameters parameters = new PageDrawerParameters(null); // Create a valid parameters object
        PageDrawer instance = new PageDrawer(parameters);
        int windingRule = 0;
        Assertions.assertDoesNotThrow(() -> instance.fillAndStrokePath(windingRule));
    }

    @Test
    public void fillAndStrokePath_invalidWindingRule() throws IOException {
        PageDrawerParameters parameters = new PageDrawerParameters(null); // Create a valid parameters object
        PageDrawer instance = new PageDrawer(parameters);
        int windingRule = -1; // Assuming -1 is invalid
        Assertions.assertThrows(IOException.class, () -> instance.fillAndStrokePath(windingRule));
    }

    @Test
    public void fillAndStrokePath_nullWindingRule() throws Exception {
        PageDrawerParameters parameters = new PageDrawerParameters(null); // Create a valid parameters object
        PageDrawer instance = new PageDrawer(parameters);
        Integer windingRule = null; // TODO: Adjust if necessary
        Assertions.assertThrows(NullPointerException.class, () -> instance.fillAndStrokePath(windingRule));
    }
}