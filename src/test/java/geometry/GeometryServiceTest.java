package geometry;


import ehu.java.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class GeometryServiceTest {

    private final GeometryService service = new GeometryService();

    @ParameterizedTest
    @CsvSource({
            // x1,y1, x2,y2, expectedType, expectedEndpointOnLine, expectedPerpendicular

            // D1: infinite points (both on line)
            "1,1, 6,4, INFINITE_POINTS, false, false",

            // D2: one point (endpoint on line)
            "1,1, 3,3, ONE_POINT, true, false",

            // D3: boundary crossing (-1 to +1)
            "3,2, 4,3, ONE_POINT, false, false",

            // D4: boundary same side (-1 to -1)
            "3,2, 8,5, NO_INTERSECTION, false, false",

            // D5: perpendicular + crossing, not endpoint
            "4,3, 7,-2, ONE_POINT, false, true",

            // D6: perpendicular + endpoint on line
            "1,1, 4,-4, ONE_POINT, true, true"
    })
    void domainBasedTests(
            int x1, int y1,
            int x2, int y2,
            IntersectionType expectedType,
            boolean expectedEndpointOnLine,
            boolean expectedPerpendicular
    ) {
        LineSegment segment = new LineSegment(new Point(x1, y1), new Point(x2, y2));
        SegmentAnalysis analysis = service.analyze(segment);

        assertEquals(expectedType, analysis.intersectionType());

        // Only required when ONE_POINT (as per task), but we assert anyway for consistency
        assertEquals(expectedEndpointOnLine, analysis.endpointOnLine());
        assertEquals(expectedPerpendicular, analysis.perpendicular());
    }
}
