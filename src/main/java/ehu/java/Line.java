package ehu.java;

public class Line {

    private final int A;
    private final int B;
    private final int C;

    public Line(int a, int b, int c) {
        this.A = a;
        this.B = b;
        this.C = c;
    }

    public static Line defaultLine() {
        return new Line(-3, 5, -2);
    }

    public int valueAt(Point p) {
        return A * p.getX() + B * p.getY() + C;
    }

    public boolean isPointOnLine(Point p) {
        return valueAt(p) == 0;
    }

    public double slope() {
        return -(double) A / B;
    }
}
