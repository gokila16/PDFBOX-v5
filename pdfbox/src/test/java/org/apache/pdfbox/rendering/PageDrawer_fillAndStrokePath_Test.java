package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import org.apache.pdfbox.contentstream.PageDrawer;

public class PageDrawer_fillAndStrokePath_Test {

    @Test
    public void fillAndStrokePath_success() throws Exception {
        PageDrawer instance = new PageDrawer(/* PageDrawerParameters */null);
        int windingRule = 0;
        Assertions.assertDoesNotThrow(() -> instance.fillAndStrokePath(windingRule));
    }

    @Test
    public void fillAndStrokePath_ioExceptionFromFillPath() throws Exception {
        PageDrawer instance = new PageDrawer(/* PageDrawerParameters */null);
        int windingRule = -1;
        Assertions.assertThrows(IOException.class, () -> instance.fillAndStrokePath(windingRule));
    }
}