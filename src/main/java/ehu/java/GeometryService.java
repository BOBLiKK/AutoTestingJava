package ehu.java;

public class GeometryService {

    private final Line line = Line.defaultLine();

    public IntersectionType checkIntersection(LineSegment segment) {

        int f1 = line.valueAt(segment.getP1());
        int f2 = line.valueAt(segment.getP2());

        if (f1 == 0 && f2 == 0) {
            return IntersectionType.INFINITE_POINTS;
        }

        if (f1 == 0 || f2 == 0) {
            return IntersectionType.ONE_POINT;
        }

        if ((f1 > 0 && f2 < 0) || (f1 < 0 && f2 > 0)) {
            return IntersectionType.ONE_POINT;
        }

        return IntersectionType.NO_INTERSECTION;
    }

    public boolean isPerpendicular(LineSegment segment) {
        try {
            double k1 = line.slope();
            double k2 = segment.slope();
            return Math.abs(k1 * k2 + 1) < 1e-9;
        } catch (ArithmeticException e) {
            return false;
        }
    }

    public boolean isAnyEndpointOnLine(LineSegment segment) {
        return line.isPointOnLine(segment.getP1()) ||
                line.isPointOnLine(segment.getP2());
    }
}

