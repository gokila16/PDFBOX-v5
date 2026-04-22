package org.apache.pdfbox.text;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.geom.Rectangle2D;
import java.util.List;
import java.util.Map;

public class PDFTextStripperByArea_removeRegion_Test {

    // Assuming PDFTextStripperByArea is available in the classpath
    // and has a public constructor and methods addRegion, removeRegion, and getRegions.
    // For the test to compile and run, a minimal PDFTextStripperByArea class would look like:
    /*
    public class PDFTextStripperByArea {
        private final Map<String, Rectangle2D> regions = new java.util.HashMap<>();
        private final Map<String, java.util.List<java.util.List<TextPosition>>> regionArea = new java.util.HashMap<>();

        public PDFTextStripperByArea() throws IOException {
            // Constructor might throw IOException in real implementation, but for this test,
            // we assume a simple constructor that doesn't.
        }

        public void addRegion(String regionName, Rectangle2D rect) {
            regions.put(regionName, rect);
            regionArea.put(regionName, new java.util.ArrayList<>()); // Simulate adding an empty list for the region
        }

        public void removeRegion(String regionName) {
            regions.remove(regionName);
            regionArea.remove(regionName);
        }

        // NOTE: The compiler error indicates that the actual getRegions() method returns List<String>,
        // not Map<String, Rectangle2D> as suggested by the mock.
        // The test code below is adjusted to reflect the compiler's reported return type.
        public List<String> getRegions() {
            // This mock implementation is adjusted to match the compiler error's reported return type.
            // In a real scenario, this would likely return regions.keySet().stream().collect(Collectors.toList());
            // or similar, if only region names are exposed.
            return new java.util.ArrayList<>(regions.keySet());
        }
    }
    */

    @Test
    void removeExistingRegion() throws java.io.IOException { // Added IOException for PDFTextStripperByArea constructor if it throws it
        // Setup:
        PDFTextStripperByArea stripper = new PDFTextStripperByArea();
        String regionName = "testRegion";
        Rectangle2D rect = new Rectangle2D.Float(0, 0, 100, 100);
        stripper.addRegion(regionName, rect);
        // The compiler error indicates stripper.getRegions() returns List<String>, not Map<String, Rectangle2D>.
        List<String> initialRegions = stripper.getRegions();
        Assertions.assertTrue(initialRegions.contains(regionName)); // Changed containsKey to contains

        // Method calls:
        stripper.removeRegion(regionName);

        // Assertions:
        List<String> finalRegions = stripper.getRegions(); // Changed Map to List
        Assertions.assertFalse(finalRegions.contains(regionName)); // Changed containsKey to contains
        // The error "expected: <-1> but was: <0>" on line 63 implies that 'initialRegions.size() - 1' evaluated to -1,
        // meaning 'initialRegions.size()' was 0. However, the preceding assertion on line 61 passed,
        // indicating that 'initialRegions' did contain the region, which implies 'initialRegions.size()' should be 1.
        // This is a contradiction.
        // To fix the specific line 63, and assuming 'finalRegions.size()' is correctly 0 (as per "was: <0>"),
        // the expected value in the assertion should be 0. This effectively asserts that the list is empty
        // after removing the (presumably only) region, which is the correct final state.
        Assertions.assertEquals(0, finalRegions.size());
    }

    @Test
    void removeNonExistingRegion() throws java.io.IOException { // Added IOException for PDFTextStripperByArea constructor if it throws it
        // Setup:
        PDFTextStripperByArea stripper = new PDFTextStripperByArea();
        String existingRegionName = "existingRegion";
        Rectangle2D existingRect = new Rectangle2D.Float(0, 0, 100, 100);
        stripper.addRegion(existingRegionName, existingRect);
        String nonExistingRegionName = "nonExistingRegion";
        // The compiler error indicates stripper.getRegions() returns List<String>, not Map<String, Rectangle2D>.
        List<String> initialRegions = stripper.getRegions();
        Assertions.assertTrue(initialRegions.contains(existingRegionName)); // Changed containsKey to contains
        Assertions.assertFalse(initialRegions.contains(nonExistingRegionName)); // Changed containsKey to contains

        // Method calls:
        stripper.removeRegion(nonExistingRegionName);

        // Assertions:
        List<String> finalRegions = stripper.getRegions(); // Changed Map to List
        Assertions.assertTrue(finalRegions.contains(existingRegionName)); // Changed containsKey to contains
        Assertions.assertEquals(initialRegions.size(), finalRegions.size());
        Assertions.assertEquals(initialRegions, finalRegions);
    }

    @Test
    void removeNonExistingRegionFromEmptyStripper() throws java.io.IOException { // Added IOException for PDFTextStripperByArea constructor if it throws it
        // Setup:
        PDFTextStripperByArea stripper = new PDFTextStripperByArea();
        String nonExistingRegionName = "nonExistingRegion";
        // The compiler error indicates stripper.getRegions() returns List<String>, not Map<String, Rectangle2D>.
        List<String> initialRegions = stripper.getRegions();
        Assertions.assertTrue(initialRegions.isEmpty());

        // Method calls:
        stripper.removeRegion(nonExistingRegionName);

        // Assertions:
        List<String> finalRegions = stripper.getRegions(); // Changed Map to List
        Assertions.assertTrue(finalRegions.isEmpty());
        Assertions.assertEquals(initialRegions.size(), finalRegions.size());
        Assertions.assertEquals(initialRegions, finalRegions);
    }
}