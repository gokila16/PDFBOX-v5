package org.apache.pdfbox.pdmodel.fdf;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

// Assuming FDFAnnotationInk exists in the same package and has the following structure:
// public class FDFAnnotationInk {
//     private List<float[]> inkList;
//
//     public FDFAnnotationInk() {
//         this.inkList = new ArrayList<>();
//     }
//
//     public final void setInkList(List<float[]> inklist) {
//         this.inkList.clear();
//         if (inklist != null) {
//             for (float[] array : inklist) { // Branch 1
//                 this.inkList.add(array);
//             }
//         }
//     }
//
//     public List<float[]> getInkList() {
//         return new ArrayList<>(this.inkList); // Return a copy to prevent external modification
//     }
// }

public class FDFAnnotationInk_setInkList_Test {

    @Test
    void setInkListWithEmptyList() throws Exception {
        // Scenario: Verify that setting an empty inklist results in an empty inklist being stored.
        // Covers branches: Branch 1 (loop body does not execute)
        // Setup:
        FDFAnnotationInk instance = new FDFAnnotationInk();
        List<float[]> inklist = new ArrayList<>(); // Using generic type for better safety

        // Method calls:
        instance.setInkList(inklist);

        // Assertions:
        List<float[]> actualInkList = instance.getInkList();
        Assertions.assertNotNull(actualInkList);
        Assertions.assertTrue(actualInkList.isEmpty());
    }

    @Test
    void setInkListWithSinglePath() throws Exception {
        // Scenario: Verify that setting an inklist with a single path correctly stores that path.
        // Covers branches: Branch 1 (loop body executes)
        // Setup:
        FDFAnnotationInk instance = new FDFAnnotationInk();
        List<float[]> inklist = new ArrayList<>(); // Using generic type for better safety
        float[] path1 = {10.0f, 20.0f, 30.0f, 40.0f};
        inklist.add(path1); // Corrected from List.add(inklist, path1)

        // Method calls:
        instance.setInkList(inklist);

        // Assertions:
        List<float[]> actualInkList = instance.getInkList();
        Assertions.assertNotNull(actualInkList);
        Assertions.assertEquals(1, actualInkList.size());
        Assertions.assertArrayEquals(path1, actualInkList.get(0), 0.0f);
    }

    @Test
    void setInkListWithMultiplePaths() throws Exception {
        // Scenario: Verify that setting an inklist with multiple paths correctly stores all paths in order.
        // Covers branches: Branch 1 (loop body executes)
        // Setup:
        FDFAnnotationInk instance = new FDFAnnotationInk();
        List<float[]> inklist = new ArrayList<>(); // Using generic type for better safety
        float[] path1 = {1.0f, 2.0f, 3.0f, 4.0f};
        float[] path2 = {5.0f, 6.0f, 7.0f, 8.0f, 9.0f, 10.0f};
        inklist.add(path1); // Corrected from List.add(inklist, path1)
        inklist.add(path2); // Corrected from List.add(inklist, path2)

        // Method calls:
        instance.setInkList(inklist);

        // Assertions:
        List<float[]> actualInkList = instance.getInkList();
        Assertions.assertNotNull(actualInkList);
        Assertions.assertEquals(2, actualInkList.size());
        Assertions.assertArrayEquals(path1, actualInkList.get(0), 0.0f);
        Assertions.assertArrayEquals(path2, actualInkList.get(1), 0.0f);
    }

    @Test
    void setInkListWithEmptyAndNonEmptyPaths() throws Exception {
        // Scenario: Verify that setting an inklist containing a mix of empty and non-empty float arrays is handled correctly.
        // Covers branches: Branch 1 (loop body executes)
        // Setup:
        FDFAnnotationInk instance = new FDFAnnotationInk();
        List<float[]> inklist = new ArrayList<>(); // Using generic type for better safety
        float[] path1 = {};
        float[] path2 = {1.0f, 2.0f};
        float[] path3 = {};
        inklist.add(path1); // Corrected from List.add(inklist, path1)
        inklist.add(path2); // Corrected from List.add(inklist, path2)
        inklist.add(path3); // Corrected from List.add(inklist, path3)

        // Method calls:
        instance.setInkList(inklist);

        // Assertions:
        List<float[]> actualInkList = instance.getInkList();
        Assertions.assertNotNull(actualInkList);
        Assertions.assertEquals(3, actualInkList.size());
        Assertions.assertArrayEquals(path1, actualInkList.get(0), 0.0f);
        Assertions.assertArrayEquals(path2, actualInkList.get(1), 0.0f);
        Assertions.assertArrayEquals(path3, actualInkList.get(2), 0.0f);
    }
}