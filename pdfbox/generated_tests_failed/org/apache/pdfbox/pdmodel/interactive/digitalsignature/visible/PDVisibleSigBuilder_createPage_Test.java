package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.io.IOException;

public class PDVisibleSigBuilder_createPage_Test {

    @Test
    void createPageSuccessfully() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        // The 'properties' variable was reassigned multiple times, making it not effectively final.
        // Local variables referenced from a lambda expression must be final or effectively final.
        // To fix this, we chain the fluent API calls to ensure 'properties' is assigned only once.
        // The original error was IllegalArgumentException: input == null! because the InputStream
        // passed to PDVisibleSignDesigner constructor was null.
        // We replace it with a non-null, empty InputStream (an anonymous class) to avoid this specific error.
        // This InputStream will immediately signal end-of-stream, preventing ImageIO.read from receiving null.
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner(new InputStream() {
                                            @Override
                                            public int read() throws IOException {
                                                return -1; // Immediately signal end of stream
                                            }
                                        })
                                            .pageWidth(612f)
                                            .height(792f);

        Assertions.assertDoesNotThrow(() -> instance.createPage(properties));
    }
}