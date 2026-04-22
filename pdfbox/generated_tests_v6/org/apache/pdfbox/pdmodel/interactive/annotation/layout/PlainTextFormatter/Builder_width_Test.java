import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;

class Builder_width_Test {

    private static class Builder {
        private float width;

        public Builder(PDAppearanceContentStream contentStream) {
            // Constructor implementation
        }

        public Builder width(float width) {
            this.width = width;
            return this;
        }
    }

    @Test
    void happyPathWidthTest() throws Exception {
        Builder instance = new Builder(null);
        instance.width(10.0f);
        Assertions.assertEquals(10.0f, instance.width);
    }

    @Test
    void edgeCaseWidthTest() throws Exception {
        Builder instance = new Builder(null);
        instance.width(0.0f);
        Assertions.assertEquals(0.0f, instance.width);
    }

    @Test
    void nullWidthTest() throws Exception {
        Builder instance = new Builder(null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.width((Float) null));
    }
}