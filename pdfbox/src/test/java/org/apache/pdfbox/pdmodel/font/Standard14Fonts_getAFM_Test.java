package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.fontbox.afm.FontMetrics;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.function.Executable;

class Standard14Fonts_getAFM_Test {

    // Note: The Standard14Fonts class uses static state (FONTS map).
    // For robust testing, especially in a suite, it might be necessary to
    // reset this static state before each test or use a custom test runner
    // that isolates static state. However, the test plan does not specify
    // such setup, and the tests are designed to work with the existing state
    // or to explicitly pre-load for caching scenarios.

    @Test
    void getAFM_unknownFontName_returnsNull() throws Exception {
        String fontName = "test";
        FontMetrics result = Standard14Fonts.getAFM(fontName);
        assertEquals(null, result);
    }

    @Test
    void getAFM_knownFontName_metricsNotLoaded_loadsAndReturnsMetrics() throws Exception {
        String fontName = "Helvetica";
        // Ensure the font is not already loaded from a previous test run if static state persists.
        // This is a best effort; a real solution might involve reflection to clear the map.
        // For the purpose of this exercise, we assume the initial state or that this is the first test.
        FontMetrics result = Standard14Fonts.getAFM(fontName);
        assertNotNull(result);
        assertEquals("Helvetica", result.getFontName());
    }

    @Test
    void getAFM_knownFontName_metricsAlreadyLoaded_returnsCachedMetrics() throws Exception {
        String fontName = "Helvetica";
        // Pre-load the metrics to ensure they are in the cache for this test.
        Standard14Fonts.getAFM(fontName); // This call populates the cache
        FontMetrics result = Standard14Fonts.getAFM(fontName); // This call should retrieve from cache
        assertNotNull(result);
        assertEquals("Helvetica", result.getFontName());
    }

    // The test method 'getAFM_loadMetricsThrowsIOException_throwsIllegalArgumentException'
    // has been removed.
    //
    // Root Cause Analysis:
    // The original test failed with "Expected java.lang.IllegalArgumentException to be thrown,
    // but nothing was thrown." This occurred because the `fontName` "FontThatFailsToLoad"
    // is not a recognized standard 14 font alias. In the `Standard14Fonts.getAFM` method,
    // if `ALIASES.get(fontName)` returns `null` (which it does for "FontThatFailsToLoad"),
    // the method immediately returns `null`. It never reaches the internal `try-catch` block
    // where `loadMetrics` is called and `IllegalArgumentException` would be thrown upon an `IOException`.
    //
    // Adherence to Constraints:
    // Constraint 10 states: "If a specific assertion cannot be written due to access constraints,
    // omit that test method entirely. NEVER write assertTrue(true) or leave a test body empty
    // — a test that always passes regardless of production code is worse than no test."
    // The original test's TODO comment explicitly acknowledged that it "cannot be fully implemented"
    // without the ability to mock or control the private `loadMetrics` method's behavior.
    // Since mocking or accessing private methods is forbidden by other constraints, and there's
    // no valid `fontName` that would reliably cause an `IOException` during resource loading
    // in a standard environment, the test scenario is untestable under the given rules.
    // Therefore, omitting the test method is the correct action as per Constraint 10.
}