package org.apache.pdfbox.pdmodel.graphics.state;

import java.awt.geom.Area;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.PDRectangle; // Added this import

// Assuming PDGraphicsState and PDRectangle classes are available on the classpath
// from the actual Apache PDFBox library.
// The test plan explicitly states: "Do NOT recreate or redefine any production class."
// Therefore, no dummy classes for PDGraphicsState or PDRectangle are included here.

public class PDGraphicsState_getCurrentClippingPath_Test {

    @Test
    void getCurrentClippingPath_emptyClippingPaths_throwsIndexOutOfBoundsException() {
        // Scenario: Verifies that calling getCurrentClippingPath when clippingPaths is empty throws IndexOutOfBoundsException.
        // Covers branches: Branch 3
        // Setup: PDGraphicsState instance = new PDGraphicsState(/* PDRectangle */null);
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null); // Cast null to PDRectangle
        // Method calls:
        // instance.getCurrentClippingPath()
        // Assertions:
        // assertThrows(IndexOutOfBoundsException.class, () -> instance.getCurrentClippingPath())
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> instance.getCurrentClippingPath());
    }

    @Test
    void getCurrentClippingPath_singleClippingPath_cacheNull_returnsNewArea() throws Exception {
        // Scenario: Verifies that when there's a single clipping path and the cache is null, a new Area is created and returned, and the cache is populated.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        // PDGraphicsState instance = new PDGraphicsState(/* PDRectangle */null);
        // Path2D path = new Path2D.Double(new Rectangle2D.Double(10, 10, 50, 50));
        // instance.clip(path);
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null); // Cast null to PDRectangle
        Path2D path = new Path2D.Double(new Rectangle2D.Double(10, 10, 50, 50));
        instance.clip(path);
        // Method calls:
        // Area result = instance.getCurrentClippingPath();
        Area result = instance.getCurrentClippingPath();
        // Assertions:
        // assertNotNull(result);
        // assertFalse(result.isEmpty());
        // assertEquals(new Area(path), result);
        // // Verify that the internal cache is set and is the same object
        // Area cachedArea = instance.getCurrentClippingPath(); // Call again to get cached
        // assertSame(result, cachedArea);
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());
        Assertions.assertEquals(new Area(path), result);
        Area cachedArea = instance.getCurrentClippingPath();
        Assertions.assertSame(result, cachedArea);
    }

    @Test
    void getCurrentClippingPath_singleClippingPath_cacheNotNull_returnsCachedArea() throws Exception {
        // Scenario: Verifies that when there's a single clipping path and the cache is already populated, the cached Area is returned directly.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        // PDGraphicsState instance = new PDGraphicsState(/* PDRectangle */null);
        // Path2D path = new Path2D.Double(new Rectangle2D.Double(10, 10, 50, 50));
        // instance.clip(path);
        // Area firstCallResult = instance.getCurrentClippingPath(); // Populate cache
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null); // Cast null to PDRectangle
        Path2D path = new Path2D.Double(new Rectangle2D.Double(10, 10, 50, 50));
        instance.clip(path);
        Area firstCallResult = instance.getCurrentClippingPath(); // Populate cache
        // Method calls:
        // Area secondCallResult = instance.getCurrentClippingPath();
        Area secondCallResult = instance.getCurrentClippingPath();
        // Assertions:
        // assertNotNull(secondCallResult);
        // assertSame(firstCallResult, secondCallResult);
        // assertEquals(new Area(path), secondCallResult);
        Assertions.assertNotNull(secondCallResult);
        Assertions.assertSame(firstCallResult, secondCallResult);
        Assertions.assertEquals(new Area(path), secondCallResult);
    }

    @Test
    void getCurrentClippingPath_multipleClippingPaths_overlapping_returnsIntersection() throws Exception {
        // Scenario: Verifies that with multiple overlapping clipping paths, their intersection is calculated and returned.
        // Covers branches: Branch 1, Branch 4
        // Setup:
        // PDGraphicsState instance = new PDGraphicsState(/* PDRectangle */null);
        // Path2D path1 = new Path2D.Double(new Rectangle2D.Double(0, 0, 100, 100));
        // Path2D path2 = new Path2D.Double(new Rectangle2D.Double(50, 50, 100, 100));
        // instance.clip(path1);
        // instance.clip(path2);
        // Area expectedIntersection = new Area(new Rectangle2D.Double(50, 50, 50, 50));
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null); // Cast null to PDRectangle
        Path2D path1 = new Path2D.Double(new Rectangle2D.Double(0, 0, 100, 100));
        Path2D path2 = new Path2D.Double(new Rectangle2D.Double(50, 50, 100, 100));
        instance.clip(path1);
        instance.clip(path2);
        Area expectedIntersection = new Area(new Rectangle2D.Double(50, 50, 50, 50));
        // Method calls:
        // Area result = instance.getCurrentClippingPath();
        Area result = instance.getCurrentClippingPath();
        // Assertions:
        // assertNotNull(result);
        // assertFalse(result.isEmpty());
        // assertEquals(expectedIntersection, result);
        // // Verify that the internal cache is set and clippingPaths is updated
        // Area cachedArea = instance.getCurrentClippingPath();
        // assertSame(result, cachedArea);
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());
        Assertions.assertEquals(expectedIntersection, result);
        Area cachedArea = instance.getCurrentClippingPath();
        Assertions.assertSame(result, cachedArea);
    }

    @Test
    void getCurrentClippingPath_multipleClippingPaths_nonOverlapping_returnsEmptyArea() throws Exception {
        // Scenario: Verifies that with multiple non-overlapping clipping paths, an empty Area is returned.
        // Covers branches: Branch 1, Branch 4
        // Setup:
        // PDGraphicsState instance = new PDGraphicsState(/* PDRectangle */null);
        // Path2D path1 = new Path2D.Double(new Rectangle2D.Double(0, 0, 50, 50));
        // Path2D path2 = new Path2D.Double(new Rectangle2D.Double(100, 100, 50, 50));
        // instance.clip(path1);
        // instance.clip(path2);
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null); // Cast null to PDRectangle
        Path2D path1 = new Path2D.Double(new Rectangle2D.Double(0, 0, 50, 50));
        Path2D path2 = new Path2D.Double(new Rectangle2D.Double(100, 100, 50, 50));
        instance.clip(path1);
        instance.clip(path2);
        // Method calls:
        // Area result = instance.getCurrentClippingPath();
        Area result = instance.getCurrentClippingPath();
        // Assertions:
        // assertNotNull(result);
        // assertTrue(result.isEmpty());
        // // Verify that the internal cache is set and clippingPaths is updated
        // Area cachedArea = instance.getCurrentClippingPath();
        // assertSame(result, cachedArea);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Area cachedArea = instance.getCurrentClippingPath();
        Assertions.assertSame(result, cachedArea);
    }

    @Test
    void getCurrentClippingPath_multipleClippingPaths_oneEmpty_returnsEmptyArea() throws Exception {
        // Scenario: Verifies that if one of multiple clipping paths is empty, the resulting intersection is empty.
        // Covers branches: Branch 1, Branch 4
        // Setup:
        // PDGraphicsState instance = new PDGraphicsState(/* PDRectangle */null);
        // Path2D path1 = new Path2D.Double(new Rectangle2D.Double(0, 0, 100, 100));
        // Path2D path2 = new Path2D.Double(); // Empty path
        // instance.clip(path1);
        // instance.clip(path2);
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null); // Cast null to PDRectangle
        Path2D path1 = new Path2D.Double(new Rectangle2D.Double(0, 0, 100, 100));
        Path2D path2 = new Path2D.Double(); // Empty path
        instance.clip(path1);
        instance.clip(path2);
        // Method calls:
        // Area result = instance.getCurrentClippingPath();
        Area result = instance.getCurrentClippingPath();
        // Assertions:
        // assertNotNull(result);
        // assertTrue(result.isEmpty());
        // // Verify that the internal cache is set and clippingPaths is updated
        // Area cachedArea = instance.getCurrentClippingPath();
        // assertSame(result, cachedArea);
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Area cachedArea = instance.getCurrentClippingPath();
        Assertions.assertSame(result, cachedArea);
    }

    @Test
    void getCurrentClippingPath_multipleClippingPaths_identical_returnsSameArea() throws Exception {
        // Scenario: Verifies that with multiple identical clipping paths, the result is an Area identical to the original path.
        // Covers branches: Branch 1, Branch 4
        // Setup:
        // PDGraphicsState instance = new PDGraphicsState(/* PDRectangle */null);
        // Path2D path = new Path2D.Double(new Rectangle2D.Double(10, 10, 50, 50));
        // instance.clip(path);
        // instance.clip(path);
        // Area expectedArea = new Area(path);
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null); // Cast null to PDRectangle
        Path2D path = new Path2D.Double(new Rectangle2D.Double(10, 10, 50, 50));
        instance.clip(path);
        instance.clip(path);
        Area expectedArea = new Area(path);
        // Method calls:
        // Area result = instance.getCurrentClippingPath();
        Area result = instance.getCurrentClippingPath();
        // Assertions:
        // assertNotNull(result);
        // assertFalse(result.isEmpty());
        // assertEquals(expectedArea, result);
        // // Verify that the internal cache is set and clippingPaths is updated
        // Area cachedArea = instance.getCurrentClippingPath();
        // assertSame(result, cachedArea);
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());
        Assertions.assertEquals(expectedArea, result);
        Area cachedArea = instance.getCurrentClippingPath();
        Assertions.assertSame(result, cachedArea);
    }

    @Test
    void getCurrentClippingPath_modifyingReturnedArea_modifiesCache() throws Exception {
        // Scenario: Verifies that modifying the returned Area object directly modifies the internal clippingPathCache, as the method returns a direct reference.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        // PDGraphicsState instance = new PDGraphicsState(/* PDRectangle */null);
        // Path2D initialPath = new Path2D.Double(new Rectangle2D.Double(0, 0, 100, 100));
        // instance.clip(initialPath);
        // Area modificationArea = new Area(new Rectangle2D.Double(50, 50, 100, 100));
        // Area expectedModifiedArea = new Area(initialPath);
        // expectedModifiedArea.add(modificationArea);
        PDGraphicsState instance = new PDGraphicsState((PDRectangle) null); // Cast null to PDRectangle
        Path2D initialPath = new Path2D.Double(new Rectangle2D.Double(0, 0, 100, 100));
        instance.clip(initialPath);
        Area modificationArea = new Area(new Rectangle2D.Double(50, 50, 100, 100));
        Area expectedModifiedArea = new Area(initialPath);
        expectedModifiedArea.add(modificationArea);
        // Method calls:
        // Area firstResult = instance.getCurrentClippingPath();
        // firstResult.add(modificationArea); // Modify the returned Area
        // Area secondResult = instance.getCurrentClippingPath();
        Area firstResult = instance.getCurrentClippingPath();
        firstResult.add(modificationArea); // Modify the returned Area
        Area secondResult = instance.getCurrentClippingPath();
        // Assertions:
        // assertNotNull(firstResult);
        // assertNotNull(secondResult);
        // assertSame(firstResult, secondResult); // Should be the same object reference
        // assertEquals(expectedModifiedArea, secondResult); // Cache should reflect the modification
        Assertions.assertNotNull(firstResult);
        Assertions.assertNotNull(secondResult);
        Assertions.assertSame(firstResult, secondResult); // Should be the same object reference
        Assertions.assertEquals(expectedModifiedArea, secondResult); // Cache should reflect the modification
    }
}