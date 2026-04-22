package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.AppearanceStyle;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter.Builder;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class Builder_style_Test {

    @Test
    void testBuilderInstantiation() throws Exception {
        // Receiver (declaring class instance):
        Builder builder = new Builder((PDAppearanceContentStream) null);
        assertNotNull(builder);
    }

    @Test
    void testBuilderStaticReference() throws Exception {
        assertNotNull(Builder.class);
    }

    @Test
    void testBuilderMethodCall() throws Exception {
        // Receiver (declaring class instance):
        Builder builder = new Builder((PDAppearanceContentStream) null);

        // Parameter 1: AppearanceStyle appearanceStyle
        AppearanceStyle appearanceStyle = new AppearanceStyle();

        // Call the style method
        Builder resultBuilder = builder.style(appearanceStyle);
        assertNotNull(resultBuilder);
    }
}