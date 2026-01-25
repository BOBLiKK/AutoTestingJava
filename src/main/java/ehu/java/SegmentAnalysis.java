package ehu.java;

public record SegmentAnalysis(
        IntersectionType intersectionType,
        boolean endpointOnLine,
        boolean perpendicular
) { }
