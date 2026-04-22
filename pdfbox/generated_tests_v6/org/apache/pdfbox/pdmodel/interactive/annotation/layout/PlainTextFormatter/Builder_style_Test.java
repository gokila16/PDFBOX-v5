package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Builder_style_Test {

    @Test
    void styleSetsAppearanceStyle() throws Exception {
        Builder instance = new Builder((PDAppearanceContentStream) null);
        AppearanceStyle appearanceStyle = new AppearanceStyle();
        instance.style(appearanceStyle);
        Assertions.assertEquals(appearanceStyle, instance.appearanceStyle);
    }

    @Test
    void styleReturnsBuilder() throws Exception {
        Builder instance = new Builder((PDAppearanceContentStream) null);
        AppearanceStyle appearanceStyle = new AppearanceStyle();
        Builder returnedInstance = instance.style(appearanceStyle);
        Assertions.assertSame(instance, returnedInstance);
    }

    @Test
    void styleHandlesNullAppearanceStyle() throws Exception {
        Builder instance = new Builder((PDAppearanceContentStream) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.style((AppearanceStyle) null));
    }
}