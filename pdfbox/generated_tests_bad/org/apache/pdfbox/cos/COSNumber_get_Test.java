import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

// Mock classes for compilation and testing purposes.
// In a real scenario, these would be actual classes from the PDFBox library.
// These mocks are designed to satisfy the compilation requirements and
// provide basic functionality for assertions (e.g., equals/hashCode).

/**
 * Base class for COSInteger and COSFloat.
 * This is a mock implementation for testing purposes.
 */
class COSNumber {
    // This is a placeholder for the actual COSNumber class.
    // The method under test is static, so it doesn't strictly need an instance.

    // Mocking the isFloat method for testing purposes, as it's an internal dependency not provided.
    // In a real scenario, this would be handled by a test double or by ensuring the inputs
    // correctly trigger the desired path based on the actual isFloat implementation.
    // For this plan, we'll assume inputs are chosen such that isFloat behaves as expected.
    private static boolean isFloat(String number) {
        // Simple heuristic for testing: if it