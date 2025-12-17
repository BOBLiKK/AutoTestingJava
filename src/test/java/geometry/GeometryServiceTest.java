package geometry;


import ehu.java.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class GeometryServiceTest {

    private final GeometryService service = new GeometryService();

    @Test
    void testPointOnLine() {
        Line line = Line.defaultLine();
        Point p = new Point(1, 1);
        assertTrue(line.isPointOnLine(p));
    }

    @ParameterizedTest
    @CsvSource({
            "0,0, 1,1, ONE_POINT",
            "0,0, 2,1, NO_INTERSECTION",
            "1,1, 3,3, ONE_POINT",
            "1,1, 6,4, INFINITE_POINTS",
            "0,1, 5,-2, ONE_POINT"
    })
    void testIntersections(
            int x1, int y1,
            int x2, int y2,
            IntersectionType expected
    ) {
        LineSegment segment = new LineSegment(
                new Point(x1, y1),
                new Point(x2, y2)
        );

        assertEquals(expected, service.checkIntersection(segment));
    }


    @Test
    void testPerpendicular() {
        LineSegment segment = new LineSegment(
                new Point(0, 0),
                new Point(3, -5)
        );
        assertTrue(service.isPerpendicular(segment));
    }

    @Test
    void testEndpointOnLine() {
        LineSegment segment = new LineSegment(
                new Point(1, 1),
                new Point(2, 3)
        );
        assertTrue(service.isAnyEndpointOnLine(segment));
    }
}
