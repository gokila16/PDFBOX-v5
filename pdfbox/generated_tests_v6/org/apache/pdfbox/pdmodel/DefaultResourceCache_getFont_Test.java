package org.apache.pdfbox.pdmodel;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;

class DefaultResourceCache_getFont_Test {

    private static class DefaultResourceCache {
        Map<COSObject, SoftReference<PDFont>> fonts = new HashMap<>();

        public PDFont getFont(COSObject indirect) {
            SoftReference<PDFont> font = fonts.get(indirect);
            if (font != null) {
                return font.get();
            }
            return null;
        }
    }

    @Test
    void getFontReturnsFontWhenPresent() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(new COSBase() {}); // Provide a valid COSBase instance
        PDFont expectedFont = new PDFont() {
            @Override
            public byte[] encode(String text) throws IOException {
                return new byte[0];
            }

            @Override
            public float getAverageFontWidth() {
                return 0;
            }

            @Override
            public float getSpaceWidth() {
                return 0;
            }

            @Override
            public float getStringWidth(String text) throws IOException {
                return 0;
            }

            @Override
            public boolean isStandard14() {
                return false;
            }

            @Override
            public String toUnicode(int code) {
                return null;
            }
        };
        instance.fonts.put(indirect, new SoftReference<>(expectedFont));
        PDFont result = instance.getFont(indirect);
        Assertions.assertEquals(expectedFont, result);
    }

    @Test
    void getFontReturnsNullWhenFontNotPresent() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(new COSBase() {}); // Provide a valid COSBase instance
        PDFont result = instance.getFont(indirect);
        Assertions.assertNull(result);
    }

    @Test
    void getFontThrowsNullPointerExceptionWhenIndirectIsNull() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        Assertions.assertThrows(NullPointerException.class, () -> instance.getFont((COSObject) null));
    }
}