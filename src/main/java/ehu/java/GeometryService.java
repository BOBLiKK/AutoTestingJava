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

    public boolean isAnyEndpointOnLine(LineSegment segment) {
        return line.isPointOnLine(segment.getP1()) || line.isPointOnLine(segment.getP2());
    }

    public boolean isPerpendicular(LineSegment segment) {
        // slope(line) = 3/5, so perpendicular slope must be -5/3
        // We can check using direction vectors to avoid division issues:
        // line direction vector for -3x + 5y - 2 =0 is (B, -A) = (5, 3)
        // segment direction vector is (dx, dy)
        // perpendicular if dot((5,3),(dx,dy)) == 0
        int dx = segment.getP2().getX() - segment.getP1().getX();
        int dy = segment.getP2().getY() - segment.getP1().getY();

        // dot product = 5*dx + 3*dy
        return (5 * dx + 3 * dy) == 0;
    }

    public SegmentAnalysis analyze(LineSegment segment) {
        IntersectionType type = checkIntersection(segment);

        if (type != IntersectionType.ONE_POINT) {
            // task asks perpendicular/endpoint check only for ONE_POINT,
            // but we return false for others to keep object consistent.
            return new SegmentAnalysis(type, false, false);
        }

        boolean endpoint = isAnyEndpointOnLine(segment);
        boolean perpendicular = isPerpendicular(segment);
        return new SegmentAnalysis(type, endpoint, perpendicular);
    }
}
