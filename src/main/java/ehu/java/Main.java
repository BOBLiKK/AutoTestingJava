package ehu.java;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter x1 y1: ");
        int x1 = scanner.nextInt();
        int y1 = scanner.nextInt();

        System.out.print("Enter x2 y2: ");
        int x2 = scanner.nextInt();
        int y2 = scanner.nextInt();

        LineSegment segment = new LineSegment(
                new Point(x1, y1),
                new Point(x2, y2)
        );

        GeometryService service = new GeometryService();

        IntersectionType result = service.checkIntersection(segment);
        System.out.println("Intersection result: " + result);

        if (result == IntersectionType.ONE_POINT) {
            System.out.println("Perpendicular: " +
                    service.isPerpendicular(segment));
            System.out.println("Endpoint on line: " +
                    service.isAnyEndpointOnLine(segment));
        }
    }
}
