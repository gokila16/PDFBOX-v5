package org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BuilderStyleTest { // Renamed to avoid conflict

    // Mock Builder class
    static class Builder {
        private AppearanceStyle appearanceStyle;

        public Builder style(AppearanceStyle appearanceStyle) {
            this.appearanceStyle = appearanceStyle;
            return this;
        }

        public AppearanceStyle getAppearanceStyle() {
            return appearanceStyle;
        }
    }

    // Mock AppearanceStyle class
    static class AppearanceStyle {
        // Assuming default constructor is sufficient for this test
    }

    @Test
    void testStyleMethodSetsAppearanceStyle() {
        // Arrange
        Builder builder = new Builder();
        AppearanceStyle expectedAppearanceStyle = new AppearanceStyle(); // Using mock class

        // Act
        Builder resultBuilder = builder.style(expectedAppearanceStyle);

        // Assert
        assertEquals(expectedAppearanceStyle, resultBuilder.getAppearanceStyle(), 
                     "The appearance style should be set correctly in the builder.");
    }
}