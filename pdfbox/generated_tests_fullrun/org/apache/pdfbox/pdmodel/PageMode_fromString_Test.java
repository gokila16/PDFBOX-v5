package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;
import java.lang.NullPointerException;

class PageMode_fromString_Test {

    // Assuming the existence of the PageMode enum with a fromString method
    // For example:
    // public enum PageMode {
    //     USE_NONE("UseNone"),
    //     USE_OUTLINES("UseOutlines"),
    //     USE_THUMBS("UseThumbs"),
    //     FULL_SCREEN("FullScreen"),
    //     USE_OC("UseOC"),
    //     USE_ATTACHMENTS("UseAttachments");
    //
    //     private final String value;
    //
    //     PageMode(String value) {
    //         this.value = value;
    //     }
    //
    //     public static PageMode fromString(String value) {
    //         for (PageMode instance : PageMode.values()) {
    //             if (instance.value.equals(value)) {
    //                 return instance;
    //             }
    //         }
    //         throw new IllegalArgumentException(value);
    //     }
    // }

    @Test
    void fromStringReturnsCorrectPageModeForFirstValue() throws Exception {
        // Setup: none
        PageMode result = PageMode.fromString("UseNone");
        Assertions.assertEquals(PageMode.USE_NONE, result);
    }

    @Test
    void fromStringReturnsCorrectPageModeForLaterValue() throws Exception {
        // Setup: none
        PageMode result = PageMode.fromString("UseOutlines");
        Assertions.assertEquals(PageMode.USE_OUTLINES, result);
    }

    @Test
    void fromStringThrowsIllegalArgumentExceptionForUnknownValue() throws Exception {
        // Setup: none
        Assertions.assertThrows(IllegalArgumentException.class, () -> PageMode.fromString("NonExistentMode"));
    }

    @Test
    void fromStringThrowsIllegalArgumentExceptionForEmptyString() throws Exception {
        // Setup: none
        Assertions.assertThrows(IllegalArgumentException.class, () -> PageMode.fromString(""));
    }

    @Test
    void fromStringThrowsNullPointerExceptionForNullInput() throws Exception {
        // Setup: none
        Assertions.assertThrows(IllegalArgumentException.class, () -> PageMode.fromString((String) null));
    }
}