package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.awt.geom.GeneralPath;
import java.awt.geom.PathIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class PDRectangle_toGeneralPath_Test {

    private static final float DELTA = 0.001f; // For float comparisons

    /**
     * Helper method to verify the segments and coordinates of a GeneralPath.
     *
     * @param path The GeneralPath to verify.
     * @param expectedSegmentTypes A list of expected segment types (e.g., PathIterator.SEG_MOVETO).
     * @param expectedCoords A list of lists, where each inner list contains the expected coordinates
     *                       for a segment. For SEG_MOVETO/LINETO, it should be [x, y].
     *                       For SEG_CLOSE, the inner list should be null.
     */
    private void verifyPathSegments(GeneralPath path, List<Integer> expectedSegmentTypes, List<List<Float>> expectedCoords) {
        Assertions.assertNotNull(path, "GeneralPath should not be null");
        PathIterator pathIterator = path.getPathIterator(null); // No transform
        float[] coords = new float[6];
        int segmentIndex = 0;

        while (!pathIterator.isDone()) {
            Assertions.assertTrue(segmentIndex < expectedSegmentTypes.size(),
                    "Too many segments in path. Expected " + expectedSegmentTypes.size() + ", got more than " + segmentIndex);

            int currentSegmentType = pathIterator.currentSegment(coords);
            int expectedSegmentType = expectedSegmentTypes.get(segmentIndex);

            Assertions.assertEquals(expectedSegmentType, currentSegmentType,
                    "Segment type mismatch at index " + segmentIndex);

            if (currentSegmentType != PathIterator.SEG_CLOSE) {
                List<Float> expectedCoordList = expectedCoords.get(segmentIndex);
                Assertions.assertNotNull(expectedCoordList, "Expected coordinates cannot be null for non-CLOSE segment at index " + segmentIndex);

                // For MOVETO and LINETO, we expect 2 coordinates (x, y)
                Assertions.assertEquals(2, expectedCoordList.size(),
                        "Expected 2 coordinates for segment at index " + segmentIndex);

                Assertions.assertEquals(expectedCoordList.get(0), coords[0], DELTA,
                        "X coordinate mismatch for segment at index " + segmentIndex);
                Assertions.assertEquals(expectedCoordList.get(1), coords[1], DELTA,
                        "Y coordinate mismatch for segment at index " + segmentIndex);
            }
            // For SEG_CLOSE, no coordinates are expected, so no assertion on coords is needed.

            pathIterator.next();
            segmentIndex++;
        }

        Assertions.assertEquals(expectedSegmentTypes.size(), segmentIndex,
                "Number of segments mismatch. Expected " + expectedSegmentTypes.size() + ", got " + segmentIndex);
    }

    @Test
    void toGeneralPath_positiveRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(0.0f);
        instance.setLowerLeftY(0.0f);
        instance.setUpperRightX(100.0f);
        instance.setUpperRightY(50.0f);

        GeneralPath resultPath = instance.toGeneralPath();

        Assertions.assertNotNull(resultPath);

        List<Integer> expectedSegmentTypes = Arrays.asList(
                PathIterator.SEG_MOVETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_CLOSE
        );

        List<List<Float>> expectedCoords = Arrays.asList(
                Arrays.asList(0.0f, 0.0f),
                Arrays.asList(100.0f, 0.0f),
                Arrays.asList(100.0f, 50.0f),
                Arrays.asList(0.0f, 50.0f),
                null // SEG_CLOSE has no coordinates
        );

        verifyPathSegments(resultPath, expectedSegmentTypes, expectedCoords);
    }

    @Test
    void toGeneralPath_negativeWidthRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(100.0f);
        instance.setLowerLeftY(0.0f);
        instance.setUpperRightX(0.0f);
        instance.setUpperRightY(50.0f);

        GeneralPath resultPath = instance.toGeneralPath();

        Assertions.assertNotNull(resultPath);

        List<Integer> expectedSegmentTypes = Arrays.asList(
                PathIterator.SEG_MOVETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_CLOSE
        );

        List<List<Float>> expectedCoords = Arrays.asList(
                Arrays.asList(100.0f, 0.0f),
                Arrays.asList(0.0f, 0.0f),
                Arrays.asList(0.0f, 50.0f),
                Arrays.asList(100.0f, 50.0f),
                null // SEG_CLOSE has no coordinates
        );

        verifyPathSegments(resultPath, expectedSegmentTypes, expectedCoords);
    }

    @Test
    void toGeneralPath_negativeHeightRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(0.0f);
        instance.setLowerLeftY(50.0f);
        instance.setUpperRightX(100.0f);
        instance.setUpperRightY(0.0f);

        GeneralPath resultPath = instance.toGeneralPath();

        Assertions.assertNotNull(resultPath);

        List<Integer> expectedSegmentTypes = Arrays.asList(
                PathIterator.SEG_MOVETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_CLOSE
        );

        List<List<Float>> expectedCoords = Arrays.asList(
                Arrays.asList(0.0f, 50.0f),
                Arrays.asList(100.0f, 50.0f),
                Arrays.asList(100.0f, 0.0f),
                Arrays.asList(0.0f, 0.0f),
                null // SEG_CLOSE has no coordinates
        );

        verifyPathSegments(resultPath, expectedSegmentTypes, expectedCoords);
    }

    @Test
    void toGeneralPath_negativeWidthAndHeightRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(100.0f);
        instance.setLowerLeftY(50.0f);
        instance.setUpperRightX(0.0f);
        instance.setUpperRightY(0.0f);

        GeneralPath resultPath = instance.toGeneralPath();

        Assertions.assertNotNull(resultPath);

        List<Integer> expectedSegmentTypes = Arrays.asList(
                PathIterator.SEG_MOVETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_CLOSE
        );

        List<List<Float>> expectedCoords = Arrays.asList(
                Arrays.asList(100.0f, 50.0f),
                Arrays.asList(0.0f, 50.0f),
                Arrays.asList(0.0f, 0.0f),
                Arrays.asList(100.0f, 0.0f),
                null // SEG_CLOSE has no coordinates
        );

        verifyPathSegments(resultPath, expectedSegmentTypes, expectedCoords);
    }

    @Test
    void toGeneralPath_zeroWidthRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(10.0f);
        instance.setLowerLeftY(0.0f);
        instance.setUpperRightX(10.0f);
        instance.setUpperRightY(50.0f);

        GeneralPath resultPath = instance.toGeneralPath();

        Assertions.assertNotNull(resultPath);

        List<Integer> expectedSegmentTypes = Arrays.asList(
                PathIterator.SEG_MOVETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_CLOSE
        );

        List<List<Float>> expectedCoords = Arrays.asList(
                Arrays.asList(10.0f, 0.0f),
                Arrays.asList(10.0f, 0.0f), // Lineto to (upperRightX, lowerLeftY)
                Arrays.asList(10.0f, 50.0f),
                Arrays.asList(10.0f, 50.0f), // Lineto to (lowerLeftX, upperRightY)
                null // SEG_CLOSE has no coordinates
        );

        verifyPathSegments(resultPath, expectedSegmentTypes, expectedCoords);
    }

    @Test
    void toGeneralPath_zeroHeightRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(0.0f);
        instance.setLowerLeftY(10.0f);
        instance.setUpperRightX(100.0f);
        instance.setUpperRightY(10.0f);

        GeneralPath resultPath = instance.toGeneralPath();

        Assertions.assertNotNull(resultPath);

        List<Integer> expectedSegmentTypes = Arrays.asList(
                PathIterator.SEG_MOVETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_CLOSE
        );

        List<List<Float>> expectedCoords = Arrays.asList(
                Arrays.asList(0.0f, 10.0f),
                Arrays.asList(100.0f, 10.0f),
                Arrays.asList(100.0f, 10.0f), // Lineto to (upperRightX, upperRightY)
                Arrays.asList(0.0f, 10.0f), // Lineto to (lowerLeftX, upperRightY)
                null // SEG_CLOSE has no coordinates
        );

        verifyPathSegments(resultPath, expectedSegmentTypes, expectedCoords);
    }

    @Test
    void toGeneralPath_zeroWidthNegativeHeightRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(10.0f);
        instance.setLowerLeftY(50.0f);
        instance.setUpperRightX(10.0f);
        instance.setUpperRightY(0.0f);

        GeneralPath resultPath = instance.toGeneralPath();

        Assertions.assertNotNull(resultPath);

        List<Integer> expectedSegmentTypes = Arrays.asList(
                PathIterator.SEG_MOVETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_CLOSE
        );

        List<List<Float>> expectedCoords = Arrays.asList(
                Arrays.asList(10.0f, 50.0f),
                Arrays.asList(10.0f, 50.0f), // Lineto to (upperRightX, lowerLeftY)
                Arrays.asList(10.0f, 0.0f),
                Arrays.asList(10.0f, 0.0f), // Lineto to (lowerLeftX, upperRightY)
                null // SEG_CLOSE has no coordinates
        );

        verifyPathSegments(resultPath, expectedSegmentTypes, expectedCoords);
    }

    @Test
    void toGeneralPath_negativeWidthZeroHeightRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(100.0f);
        instance.setLowerLeftY(10.0f);
        instance.setUpperRightX(0.0f);
        instance.setUpperRightY(10.0f);

        GeneralPath resultPath = instance.toGeneralPath();

        Assertions.assertNotNull(resultPath);

        List<Integer> expectedSegmentTypes = Arrays.asList(
                PathIterator.SEG_MOVETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_CLOSE
        );

        List<List<Float>> expectedCoords = Arrays.asList(
                Arrays.asList(100.0f, 10.0f),
                Arrays.asList(0.0f, 10.0f),
                Arrays.asList(0.0f, 10.0f), // Lineto to (upperRightX, upperRightY)
                Arrays.asList(100.0f, 10.0f), // Lineto to (lowerLeftX, upperRightY)
                null // SEG_CLOSE has no coordinates
        );

        verifyPathSegments(resultPath, expectedSegmentTypes, expectedCoords);
    }

    @Test
    void toGeneralPath_zeroWidthAndHeightRectangle() throws Exception {
        PDRectangle instance = new PDRectangle();
        instance.setLowerLeftX(10.0f);
        instance.setLowerLeftY(20.0f);
        instance.setUpperRightX(10.0f);
        instance.setUpperRightY(20.0f);

        GeneralPath resultPath = instance.toGeneralPath();

        Assertions.assertNotNull(resultPath);

        List<Integer> expectedSegmentTypes = Arrays.asList(
                PathIterator.SEG_MOVETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_LINETO,
                PathIterator.SEG_CLOSE
        );

        List<List<Float>> expectedCoords = Arrays.asList(
                Arrays.asList(10.0f, 20.0f),
                Arrays.asList(10.0f, 20.0f), // Lineto to (upperRightX, lowerLeftY)
                Arrays.asList(10.0f, 20.0f), // Lineto to (upperRightX, upperRightY)
                Arrays.asList(10.0f, 20.0f), // Lineto to (lowerLeftX, upperRightY)
                null // SEG_CLOSE has no coordinates
        );

        verifyPathSegments(resultPath, expectedSegmentTypes, expectedCoords);
    }
}