public class Main {
    public static void main(String[] args) {
        MyRectangle r1 = new MyRectangle(1, 5, 6, 1);
        System.out.println(r1);
        System.out.println("Width: " + r1.getWidth());
        System.out.println("Height: " + r1.getHeight());
        System.out.println("Area: " + r1.getArea());
        System.out.println("Perimeter: " + r1.getPerimeter());

        MyPoint p1 = new MyPoint(0, 4);
        MyPoint p2 = new MyPoint(5, 0);
        MyRectangle r2 = new MyRectangle(p1, p2);
        System.out.println(r2);
        System.out.println("Area: " + r2.getArea());
    }
}
